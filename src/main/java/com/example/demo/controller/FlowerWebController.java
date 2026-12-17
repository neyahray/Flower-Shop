package com.example.demo.controller;

import com.example.demo.model.Flower;
import com.example.demo.service.FlowerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/flowers")
public class FlowerWebController {
    private final FlowerService flowerService;

    public FlowerWebController(FlowerService flowerService) {
        this.flowerService = flowerService;
    }

    @GetMapping
    public String showFlowerList(Model model) {
        model.addAttribute("flowers", flowerService.getAllFlowers());
        return "flowers";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("flower", new Flower());
        return "add-flower";
    }

    @PostMapping("/save")
    public String saveFlower(@ModelAttribute Flower flower) {
        flowerService.addFlower(flower);
        return "redirect:/admin/flowers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("flower", flowerService.getFlowerById(id));
        return "edit-flower";
    }

    @PostMapping("/update/{id}")
    public String updateFlower(@PathVariable("id") int id, @ModelAttribute Flower flower) {
        flowerService.updateFlower(id, flower);
        return "redirect:/admin/flowers";
    }

    @PostMapping("/delete/{id}")
    public String deleteFlower(@PathVariable("id") int id) {
        flowerService.deleteFlower(id);
        return "redirect:/admin/flowers";
    }
}