package com.shivansh.eams.validation;

import com.shivansh.eams.entity.Asset;

public class AssetValidator {

    public static boolean validateAsset(Asset asset) {

        if (asset == null) {
            System.out.println("Asset cannot be null");
            return false;
        }

        if (asset.getAssetName() == null ||
                asset.getAssetName().trim().isEmpty()) {
            System.out.println("Asset name cannot be empty");
            return false;
        }

        if (asset.getAssetType() == null ||
                asset.getAssetType().trim().isEmpty()) {
            System.out.println("Asset type cannot be empty");
            return false;
        }

        return true;
    }
}