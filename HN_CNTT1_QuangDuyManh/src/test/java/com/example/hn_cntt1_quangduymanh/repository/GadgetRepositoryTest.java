package com.example.hn_cntt1_quangduymanh.repository;

import com.example.hn_cntt1_quangduymanh.model.Artword;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GadgetRepositoryTest {

    @Test
    void saveAndFindById_shouldGenerateIdAndReturnStoredCopy() {
        ArtwordRepository repository = new ArtwordRepository();
        Artword gadget = new Artword();
        gadget.setProductName("iPhone 15");
        gadget.setBrand("Apple");
        gadget.setStockQuantity(10);

        Artword saved = repository.save(gadget);
        Optional<Artword> found = repository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals(saved.getId(), found.get().getId());
        assertEquals("iPhone 15", found.get().getProductName());
        assertEquals("Apple", found.get().getBrand());
        assertEquals(10, found.get().getStockQuantity());
    }

    @Test
    void search_shouldBeCaseInsensitiveForProductNameAndBrand() {
        ArtwordRepository repository = new ArtwordRepository();

        repository.save(new Artword(null, "iPhone 15", "Apple", 7, null));
        repository.save(new Artword(null, "Galaxy S24", "Samsung", 5, null));
        repository.save(new Artword(null, "MacBook M3", "Apple", 3, null));

        List<Artword> byBrand = repository.search("apple");
        List<Artword> byName = repository.search("galaxy");

        assertEquals(2, byBrand.size());
        assertEquals(1, byName.size());
        assertEquals("Galaxy S24", byName.get(0).getProductName());
    }

    @Test
    void deleteById_shouldRemoveItemFromStorage() {
        ArtwordRepository repository = new ArtwordRepository();

        Artword saved = repository.save(new Artword(null, "ROG Ally", "Asus", 2, null));
        boolean removed = repository.deleteById(saved.getId()).isPresent();

        assertTrue(removed);
        assertTrue(repository.findById(saved.getId()).isEmpty());
        assertFalse(repository.findAll().stream().anyMatch(g -> g.getId().equals(saved.getId())));
    }
}

