package com.shivansh.eams.main;

import com.shivansh.eams.dao.AssetDAOImpl;

public class UpdateAssetDemo {

    public static void main(String[] args) {

        AssetDAOImpl dao = new AssetDAOImpl();

        dao.updateAssetType(
                3,
                "Premium Mobile"
        );
    }
}