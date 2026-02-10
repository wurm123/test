package com.movable.finance.service.repository;

import com.movable.finance.service.domain.FinancingApplication;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class FinancingApplicationRepository {
    private final Map<String, FinancingApplication> store = new ConcurrentHashMap<>();

    public FinancingApplication save(FinancingApplication application) {
        store.put(application.getApplicationId(), application);
        return application;
    }

    public Optional<FinancingApplication> findById(String applicationId) {
        return Optional.ofNullable(store.get(applicationId));
    }

    public List<FinancingApplication> findAll() {
        return store.values()
                .stream()
                .sorted(Comparator.comparing(FinancingApplication::getCreatedAt).reversed())
                .toList();
    }
}
