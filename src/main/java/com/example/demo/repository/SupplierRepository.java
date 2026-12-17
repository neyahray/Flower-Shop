package com.example.demo.repository;

import com.example.demo.model.Flower;
import com.example.demo.model.Supplier;

import java.util.List;

public interface SupplierRepository {
    List<Supplier> findAll();
    Supplier findById(Integer id);
    void save(Supplier supplier);
    int update(Integer id, Supplier supplier);
    int deleteById(Integer id);
    List<Flower> findFlowersBySupplierId(Integer supplierId);
    void addFlower(Integer supplierId, Integer flowerId);
    int removeFlower(Integer supplierId, Integer flowerId);
}
