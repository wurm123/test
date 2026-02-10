package com.movable.finance.service.domain;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class FinancingApplication {
    private String applicationId;
    private String customerId;
    private String customerName;
    private BigDecimal requestedAmount;
    private ApplicationStatus status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private String reviewerComment;
    private final List<CollateralAsset> collateralAssets = new ArrayList<>();

    public void markCreated() {
        status = ApplicationStatus.CREATED;
        createdAt = OffsetDateTime.now();
        updatedAt = createdAt;
    }

    public void addCollateral(CollateralAsset asset) {
        collateralAssets.add(asset);
        if (status == ApplicationStatus.CREATED) {
            status = ApplicationStatus.UNDER_REVIEW;
        }
        updatedAt = OffsetDateTime.now();
    }

    public void review(boolean approved, String comment) {
        if (collateralAssets.isEmpty()) {
            throw new IllegalStateException("请先录入至少一笔质押物后再审批");
        }
        if (status == ApplicationStatus.APPROVED || status == ApplicationStatus.REJECTED) {
            throw new IllegalStateException("当前申请已完成审批，不能重复审批");
        }
        reviewerComment = comment;
        status = approved ? ApplicationStatus.APPROVED : ApplicationStatus.REJECTED;
        updatedAt = OffsetDateTime.now();
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(BigDecimal requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getReviewerComment() {
        return reviewerComment;
    }

    public void setReviewerComment(String reviewerComment) {
        this.reviewerComment = reviewerComment;
    }

    public List<CollateralAsset> getCollateralAssets() {
        return collateralAssets;
    }
}
