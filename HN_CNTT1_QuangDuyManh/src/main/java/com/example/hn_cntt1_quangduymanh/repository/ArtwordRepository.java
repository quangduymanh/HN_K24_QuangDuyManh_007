package com.example.hn_cntt1_quangduymanh.repository;

import com.example.hn_cntt1_quangduymanh.model.Artword;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ArtwordRepository {

    private final Map<Long, Artword> storage = new LinkedHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public synchronized List<Artword> findAll() {
        List<Artword> gadgets = new ArrayList<>();
        for (Artword gadget : storage.values()) {
            gadgets.add(copyOf(gadget));
        }
        return gadgets;
    }

    public synchronized Optional<Artword> findById(Long id) {
        Artword gadget = storage.get(id);
        return gadget == null ? Optional.empty() : Optional.of(copyOf(gadget));
    }

    public synchronized List<Artword> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }

        String lowerKeyword = keyword.trim().toLowerCase();
        List<Artword> gadgets = new ArrayList<>();
        for (Artword gadget : storage.values()) {
            String productName = gadget.getTitle() == null ? "" : gadget.getTitle().toLowerCase();
            String brand = gadget.getArtist() == null ? "" : gadget.getArtist().toLowerCase();
            if (productName.contains(lowerKeyword) || brand.contains(lowerKeyword)) {
                gadgets.add(copyOf(gadget));
            }
        }
        return gadgets;
    }

    public synchronized Artword save(Artword gadget) {
        Long id = gadget.getId();
        if (id == null) {
            id = sequence.incrementAndGet();
            gadget.setId(id);
        }
        Artword stored = copyOf(gadget);
        storage.put(id, stored);
        return copyOf(stored);
    }

    public synchronized Optional<Artword> deleteById(Long id) {
        Artword removed = storage.remove(id);
        return removed == null ? Optional.empty() : Optional.of(copyOf(removed));
    }

    private Artword copyOf(Artword gadget) {
        if (gadget == null) {
            return null;
        }
        Artword copy = new Artword();
        copy.setId(gadget.getId());
        copy.setTitle(gadget.getTitle());
        copy.setArtist(gadget.getArtist());
        copy.setYear(gadget.getYear());
        copy.setArtImage(gadget.getArtImage());
        return copy;
    }
}

