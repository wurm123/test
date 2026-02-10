package com.movable.finance.service;

import com.movable.finance.service.domain.ApplicationStatus;
import com.movable.finance.service.domain.CollateralType;
import com.movable.finance.service.dto.AddCollateralRequest;
import com.movable.finance.service.dto.CreateApplicationRequest;
import com.movable.finance.service.dto.ReviewApplicationRequest;
import com.movable.finance.service.repository.FinancingApplicationRepository;
import com.movable.finance.service.service.FinancingApplicationService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class FinancingApplicationServiceTest {

    private final FinancingApplicationService service =
            new FinancingApplicationService(new FinancingApplicationRepository());

    @Test
    void shouldCreateAndApproveApplication() {
        String appId = createDefaultApplication();

        AddCollateralRequest collateralRequest = new AddCollateralRequest();
        collateralRequest.setAssetCode("INV-2026-01");
        collateralRequest.setAssetName("钢材库存");
        collateralRequest.setType(CollateralType.INVENTORY);
        collateralRequest.setEstimatedValue(new BigDecimal("2000000"));
        service.addCollateral(appId, collateralRequest);

        ReviewApplicationRequest reviewRequest = new ReviewApplicationRequest();
        reviewRequest.setApproved(true);
        reviewRequest.setReviewerComment("质押物充分，准入通过");
        var result = service.review(appId, reviewRequest);

        Assertions.assertEquals(ApplicationStatus.APPROVED, result.getStatus());
        Assertions.assertEquals(1, result.getCollateralAssets().size());
    }

    @Test
    void shouldRejectReviewIfNoCollateral() {
        String appId = createDefaultApplication();

        ReviewApplicationRequest reviewRequest = new ReviewApplicationRequest();
        reviewRequest.setApproved(false);
        reviewRequest.setReviewerComment("资料不足");

        Assertions.assertThrows(IllegalStateException.class, () -> service.review(appId, reviewRequest));
    }

    @Test
    void shouldRejectSecondReview() {
        String appId = createDefaultApplication();

        AddCollateralRequest collateralRequest = new AddCollateralRequest();
        collateralRequest.setAssetCode("VH-2026-01");
        collateralRequest.setAssetName("运输车辆");
        collateralRequest.setType(CollateralType.VEHICLE);
        collateralRequest.setEstimatedValue(new BigDecimal("600000"));
        service.addCollateral(appId, collateralRequest);

        ReviewApplicationRequest firstReview = new ReviewApplicationRequest();
        firstReview.setApproved(true);
        firstReview.setReviewerComment("通过");
        service.review(appId, firstReview);

        ReviewApplicationRequest secondReview = new ReviewApplicationRequest();
        secondReview.setApproved(false);
        secondReview.setReviewerComment("驳回");

        Assertions.assertThrows(IllegalStateException.class, () -> service.review(appId, secondReview));
    }

    private String createDefaultApplication() {
        CreateApplicationRequest createRequest = new CreateApplicationRequest();
        createRequest.setCustomerId("CUST-001");
        createRequest.setCustomerName("某贸易公司");
        createRequest.setRequestedAmount(new BigDecimal("1000000"));
        return service.create(createRequest).getApplicationId();
    }
}
