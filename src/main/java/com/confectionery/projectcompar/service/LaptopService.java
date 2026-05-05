package com.confectionery.projectcompar.service;

import com.example.bakerybackend.entity.Laptop;
import com.example.bakerybackend.repository.LaptopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LaptopService {

    private final LaptopRepository laptopRepository;

    public LaptopService(LaptopRepository laptopRepository) {
        this.laptopRepository = laptopRepository;
    }


    public Laptop createLaptop(Laptop laptop) {
        return laptopRepository.save(laptop);
    }


    public List<Laptop> getAllLaptops() {
        return laptopRepository.findAll();
    }


    public Optional<Laptop> getLaptopById(Long id) {
        return laptopRepository.findById(id);
    }


    public Laptop updateLaptop(Long id, Laptop updatedData) {
        return laptopRepository.findById(id).map(laptop -> {
            laptop.setModel(updatedData.getModel());
            laptop.setProcessor(updatedData.getProcessor());
            laptop.setRamGb(updatedData.getRamGb());
            laptop.setOs(updatedData.getOs());
            laptop.setPrice(updatedData.getPrice());
            laptop.setSecurityFeatures(updatedData.getSecurityFeatures());
            return laptopRepository.save(laptop);
        }).orElseThrow(() -> new RuntimeException("Ноутбук не найден!"));
    }


    public void deleteLaptop(Long id) {
        laptopRepository.deleteById(id);
    }
}