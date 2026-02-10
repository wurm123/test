package com.movable.finance.service.service;

import com.movable.finance.service.domain.CollateralAsset;
import com.movable.finance.service.domain.FinancingApplication;
import com.movable.finance.service.dto.AddCollateralRequest;
import com.movable.finance.service.dto.CreateApplicationRequest;
import com.movable.finance.service.dto.ReviewApplicationRequest;
import com.movable.finance.service.repository.FinancingApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FinancingApplicationService {

    private final FinancingApplicationRepository repository;

    public FinancingApplicationService(FinancingApplicationRepository repository) {
        this.repository = repository;
    }

    public FinancingApplication create(CreateApplicationRequest request) {
        FinancingApplication application = new FinancingApplication();
        application.setApplicationId("APP-" + UUID.randomUUID());
        application.setCustomerId(request.getCustomerId());
        application.setCustomerName(request.getCustomerName());
        application.setRequestedAmount(request.getRequestedAmount());
        application.markCreated();
        return repository.save(application);
    }

    public FinancingApplication addCollateral(String applicationId, AddCollateralRequest request) {
        FinancingApplication application = getOrThrow(applicationId);
        CollateralAsset asset = new CollateralAsset();
        asset.setAssetCode(request.getAssetCode());
        asset.setAssetName(request.getAssetName());
        asset.setType(request.getType());
        asset.setEstimatedValue(request.getEstimatedValue());
        application.addCollateral(asset);
        return repository.save(application);
    }

    public FinancingApplication review(String applicationId, ReviewApplicationRequest request) {
        FinancingApplication application = getOrThrow(applicationId);
        application.review(Boolean.TRUE.equals(request.getApproved()), request.getReviewerComment());
        return repository.save(application);
    }

    public FinancingApplication detail(String applicationId) {
        return getOrThrow(applicationId);
    }

    public List<FinancingApplication> list() {
        return repository.findAll();
    }

    private FinancingApplication getOrThrow(String applicationId) {
        return repository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("融资申请不存在: " + applicationId));
    }
}
