package com.HealthWallet.Dao;

import java.util.List;
import com.HealthWallet.model.Vital;

public interface VitalsDao {

    boolean addVital(Vital vital);

    List<Vital> getVitalsByUser(int userId);
}
