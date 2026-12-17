package com.example.demo.service;

import com.example.demo.exception.DuplicateSupplierException;
import com.example.demo.exception.InvalidSupplierException;
import com.example.demo.exception.SupplierNotFoundException;
import com.example.demo.model.Supplier;
import com.example.demo.repository.SupplierRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final FlowerService flowerService;

    public SupplierService(SupplierRepository supplierRepository, FlowerService flowerService) {
        this.supplierRepository = supplierRepository;
        this.flowerService = flowerService;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Integer id) {
        Supplier supplier = supplierRepository.findById(id);
        if (supplier == null) {
            throw new SupplierNotFoundException(id);
        }
        return supplier;
    }

    public void addSupplier(Supplier supplier) {
        validate(supplier);
        try {
            supplierRepository.save(supplier);
        } catch (DuplicateKeyException e) {
            throw new DuplicateSupplierException(supplier.getCompanyName());
        }
    }

    public void updateSupplier(Integer id, Supplier supplier) {
        validate(supplier);
        try {
            if (supplierRepository.update(id, supplier) == 0) {
                throw new SupplierNotFoundException(id);
            }
        } catch (DuplicateKeyException e) {
            throw new DuplicateSupplierException(supplier.getCompanyName());
        }
    }

    public void deleteSupplier(Integer id) {
        if (supplierRepository.deleteById(id) == 0) {
            throw new SupplierNotFoundException(id);
        }
    }

    public void addFlowerToSupplier(Integer supplierId, Integer flowerId) {
        getSupplierById(supplierId);
        flowerService.getFlowerById(flowerId);
        try {
            supplierRepository.addFlower(supplierId, flowerId);
        } catch (DuplicateKeyException e) {
            throw new InvalidSupplierException("This supplier already supplies this flower");
        }
    }

    public void removeFlowerFromSupplier(Integer supplierId, Integer flowerId) {
        if (supplierRepository.removeFlower(supplierId, flowerId) == 0) {
            throw new InvalidSupplierException("This supplier does not supply this flower");
        }
    }

    private void validate(Supplier supplier) {
        if (supplier.getCompanyName() == null || supplier.getCompanyName().isBlank()) {
            throw new InvalidSupplierException("Name must not be empty");
        }
    }


}
