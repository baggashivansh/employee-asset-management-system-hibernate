package com.shivansh.eams.dao;

import com.shivansh.eams.entity.Asset;

public interface AssetDAO {

    // Create Asset
    void saveAsset(Asset asset);

    // Asset ID se asset fetch karega
    Asset getAssetById(int assetId);

    // Existing asset update karega
    void updateAsset(Asset asset);

    // Asset delete karega
    void deleteAsset(Asset asset);

    //update asset
    void updateAssetType(int assetId, String newType);
}