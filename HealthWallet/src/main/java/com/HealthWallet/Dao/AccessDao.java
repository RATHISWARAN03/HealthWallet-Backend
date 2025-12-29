package com.HealthWallet.Dao;

public interface AccessDao {
    boolean grantAccess(int reportId, int ownerId, int sharedId, String accessType);
    boolean hasAccess(int reportId, int userId, String accessType);
}
