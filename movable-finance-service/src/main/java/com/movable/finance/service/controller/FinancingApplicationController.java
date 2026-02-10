package com.movable.finance.service.controller;

import com.movable.finance.service.domain.FinancingApplication;
import com.movable.finance.service.dto.AddCollateralRequest;
import com.movable.finance.service.dto.CreateApplicationRequest;
import com.movable.finance.service.dto.ReviewApplicationRequest;
import com.movable.finance.service.service.FinancingApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/financing-applications")
public class FinancingApplicationController {

    private final FinancingApplicationService service;

    public FinancingApplicationController(FinancingApplicationService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FinancingApplication create(@Valid @RequestBody CreateApplicationRequest request) {
        return service.create(request);
    }

    @PostMapping("/{applicationId}/collateral")
    public FinancingApplication addCollateral(@PathVariable String applicationId,
                                              @Valid @RequestBody AddCollateralRequest request) {
        return service.addCollateral(applicationId, request);
    }

    @PostMapping("/{applicationId}/review")
    public FinancingApplication review(@PathVariable String applicationId,
                                       @Valid @RequestBody ReviewApplicationRequest request) {
        return service.review(applicationId, request);
    }

    @GetMapping("/{applicationId}")
    public FinancingApplication detail(@PathVariable String applicationId) {
        return service.detail(applicationId);
    }

    @GetMapping
    public List<FinancingApplication> list() {
        return service.list();
    }
}
