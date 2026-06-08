package com.shivansh.eams.main;

import com.shivansh.eams.dao.AssetDAOImpl;
import com.shivansh.eams.entity.Asset;

public class DeleteAssetDemo {

    public static void main(String[] args) {

        AssetDAOImpl assetDAO =
                new AssetDAOImpl();

        // Asset fetch karenge
        Asset asset =
                assetDAO.getAssetById(4);

        if (asset != null) {

            System.out.println("Deleting Asset:");
            System.out.println(asset);

            assetDAO.deleteAsset(asset);

        } else {

            System.out.println("Asset Not Found!");
        }
    }
}