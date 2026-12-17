package com.example.demo.service;

import com.example.demo.exception.*;
import com.example.demo.model.Flower;
import com.example.demo.repository.FlowerRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FlowerService {
    private final FlowerRepository flowerRepository;

    public FlowerService(FlowerRepository flowerRepository) {
        this.flowerRepository = flowerRepository;
    }

    public List<Flower> getAllFlowers() {
        return flowerRepository.findAll();
    }

    public Flower getFlowerById(Integer id) {
        Flower flower = flowerRepository.findById(id);
        if (flower == null) {
            throw new FlowerNotFoundException(id);
        }
        return flower;
    }

    public void addFlower(Flower flower) {
        validate(flower);
        if (flower.getImageUrl() == null || flower.getImageUrl().isBlank()) {
            flower.setImageUrl(findImageUrl(flower));
        }
        try {
            flowerRepository.save(flower);
        } catch (DuplicateKeyException e) {
            throw new DuplicateFlowerException(flower.getName());
        }
    }

    public void updateFlower(Integer id, Flower flower) {
        validate(flower);
        if (flower.getImageUrl() == null || flower.getImageUrl().isBlank()) {
            flower.setImageUrl(findImageUrl(flower));
        }
        try {
            if (flowerRepository.update(id, flower) == 0) {
                throw new FlowerNotFoundException(id);
            }
        } catch (DuplicateKeyException e) {
            throw new DuplicateFlowerException(flower.getName());
        }
    }

    public void deleteFlower(Integer id) {
        try {
            if (flowerRepository.deleteById(id) == 0) {
                throw new FlowerNotFoundException(id);
            }
        } catch (DataIntegrityViolationException e) {
            throw new FlowerInUseException(id);
        }
    }

    private void validate(Flower flower) {
        if (flower.getName() == null || flower.getName().isBlank()) {
            throw new InvalidFlowerException("Name must not be empty");
        }
        if (flower.getCategory() == null || flower.getCategory().isBlank()) {
            throw new InvalidFlowerException("Category must not be empty");
        }
        if (flower.getColor() == null || flower.getColor().isBlank()) {
            throw new InvalidFlowerException("Color must not be empty");
        }
        if (flower.getStemSize() == null || flower.getStemSize() <= 0) {
            throw new InvalidFlowerException("Stem size must be greater than 0");
        }
    }

    public List<Flower> searchFlowers(String category, String color) {
        return flowerRepository.search(category, color);
    }

    public List<String> getAllCategories() {
        return flowerRepository.findAllCategories();
    }

    public List<String> getAllColors() {
        return flowerRepository.findAllColors();
    }

    private String findImageUrl(Flower flower) {
        String color = flower.getColor().trim().toLowerCase().replace(" ", "-");
        String category = flower.getCategory().trim().toLowerCase().replace(" ", "-");
        String[] extensions = {".jpg", ".jpeg", ".png", ".webp"};
        for (String ext : extensions) {
            String path = "/css/images/" + color + "-" + category + ext;
            if (new ClassPathResource("static" + path).exists()) {
                return path;
            }
        }
        return null;
    }


    private static final Map<String, String> passwordsBase = new HashMap<>();
    static {
        passwordsBase.put("admin", "admin123");
    }

    public boolean checkPassword(String username, String password) {
        boolean a = false;
        for (Map.Entry<String, String> e : passwordsBase.entrySet()) {
            if (e.getKey().equals(username) && e.getValue().equals(password)) {
                a = true;
            }
        }
        return a;
    }

    public void decreaseStock(Flower flower, int quantity) {
        if (flowerRepository.decreaseStock(flower.getFlowerId(), quantity) == 0) {
            Flower current = getFlowerById(flower.getFlowerId());
            throw new InsufficientStockException(current.getName(), current.getStockQuantity());
        }
    }

    public void increaseStock(Integer flowerId, int quantity) {
        flowerRepository.increaseStock(flowerId, quantity);
    }
}