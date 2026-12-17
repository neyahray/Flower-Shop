package com.example.demo.controller;

import com.example.demo.model.Flower;
import com.example.demo.model.Supplier;
import com.example.demo.service.FlowerService;
import com.example.demo.service.SupplierService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/suppliers")
public class SupplierController {
    private final SupplierService supplierService;
    private final FlowerService flowerService;

    public SupplierController(SupplierService supplierService, FlowerService flowerService) {
        this.supplierService = supplierService;
        this.flowerService = flowerService;
    }

    @GetMapping
    public String showSupplierList(Model model) {
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "suppliers";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "add-supplier";
    }

    @PostMapping("/save")
    public String saveSupplier(@ModelAttribute Supplier supplier) {
        supplierService.addSupplier(supplier);
        return "redirect:/admin/suppliers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("supplier", supplierService.getSupplierById(id));
        return "edit-supplier";
    }

    @PostMapping("/update/{id}")
    public String updateSupplier(@PathVariable("id") int id, @ModelAttribute Supplier supplier) {
        supplierService.updateSupplier(id, supplier);
        return "redirect:/admin/suppliers";
    }

    @PostMapping("/delete/{id}")
    public String deleteSupplier(@PathVariable("id") int id) {
        supplierService.deleteSupplier(id);
        return "redirect:/admin/suppliers";
    }


    @GetMapping("/{id}/flowers")
    public String showSupplierFlowers(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("supplier", supplierService.getSupplierById(id));
        model.addAttribute("allFlowers", flowerService.getAllFlowers());
        return "supplier-flowers";
    }

    @PostMapping("/{id}/flowers/add")
    public String addFlower(@PathVariable("id") Integer id, @RequestParam("flowerId") Integer flowerId) {
        supplierService.addFlowerToSupplier(id, flowerId);
        return "redirect:/admin/suppliers/" + id + "/flowers";
    }

    @PostMapping("/{id}/flowers/remove")
    public String removeFlower(@PathVariable("id") Integer id, @RequestParam("flowerId") Integer flowerId) {
        supplierService.removeFlowerFromSupplier(id, flowerId);
        return "redirect:/admin/suppliers/" + id + "/flowers";
    }

}
