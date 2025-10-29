package com.example.sklep.service;

import com.example.sklep.model.Product;
import com.example.sklep.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Product add(Product p, Long userId) {
        p.setUserId(userId);
        p.setDataDodania(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        if (p.getIloscKupionychSztuk() == 0) {
            p.setIloscKupionychSztuk(0);
        }
        return repo.save(p);
    }

    public Product update(Long id, Product p, Long userId) {
        Product existing = repo.findById(id).orElseThrow();

        if (!existing.getUserId().equals(userId)) {
            throw new RuntimeException("Brak uprawnień");
        }

        existing.setNazwa(p.getNazwa());
        existing.setOpis(p.getOpis());
        existing.setCena(p.getCena());
        existing.setIloscKupionychSztuk(p.getIloscKupionychSztuk());
        return repo.save(existing);
    }

    public void delete(Long id, Long userId) {
        Product existing = repo.findById(id).orElseThrow();

        if (!existing.getUserId().equals(userId)) {
            throw new RuntimeException("Brak uprawnień");
        }

        repo.deleteById(id);
    }

    public Product incrementPurchases(Long id) {
        Product existing = repo.findById(id).orElseThrow();
        existing.setIloscKupionychSztuk(existing.getIloscKupionychSztuk() + 1);
        return repo.save(existing);
    }
}