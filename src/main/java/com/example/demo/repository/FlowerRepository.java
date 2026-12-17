package com.example.demo.repository;

import com.example.demo.model.Flower;
import java.util.List;
import java.util.Optional;

public interface FlowerRepository {
    List<Flower> findAll();
    Flower findById(Integer id);
    void save(Flower flower);
    int update(Integer id, Flower flower);
    int deleteById(Integer id);
    List<Flower> search(String category, String color);
    List<String> findAllCategories();
    List<String> findAllColors();
    int decreaseStock(Integer flowerId, int quantity);
    void increaseStock(Integer flowerId, int quantity);
}