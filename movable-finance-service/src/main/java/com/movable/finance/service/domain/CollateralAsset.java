package com.movable.finance.service.domain;

import java.math.BigDecimal;

public class CollateralAsset {
    private String assetCode;
    private String assetName;
    private CollateralType type;
    private BigDecimal estimatedValue;

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public CollateralType getType() {
        return type;
    }

    public void setType(CollateralType type) {
        this.type = type;
    }

    public BigDecimal getEstimatedValue() {
        return estimatedValue;
    }

    public void setEstimatedValue(BigDecimal estimatedValue) {
        this.estimatedValue = estimatedValue;
    }
}
