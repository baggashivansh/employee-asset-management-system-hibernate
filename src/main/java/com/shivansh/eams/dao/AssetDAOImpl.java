package com.shivansh.eams.dao;

import com.shivansh.eams.entity.Asset;
import com.shivansh.eams.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AssetDAOImpl implements AssetDAO {

    @Override
    public void saveAsset(Asset asset) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(asset);

            transaction.commit();

            System.out.println("Asset Added Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    @Override
    public Asset getAssetById(int assetId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Asset.class, assetId);
        }
    }

    @Override
    public void updateAsset(Asset asset) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(asset);

            transaction.commit();

            System.out.println("Asset Updated Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    @Override
    public void updateAssetType(int assetId, String newType) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Asset asset = session.get(Asset.class, assetId);

            if (asset == null) {
                System.out.println("Asset Not Found!");
                return;
            }

            asset.setAssetType(newType);

            session.merge(asset);

            transaction.commit();

            System.out.println("Asset Type Updated Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    

    @Override
    public void deleteAsset(Asset asset) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.remove(asset);

            transaction.commit();

            System.out.println("Asset Deleted Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}