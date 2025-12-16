package com.ibss.dao;

import com.ibss.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    // ===== TOTAL VESSELS =====
    public static int getVesselCount() {
        return getCount("SELECT COUNT(*) FROM IBSS_Vessels");
    }

    // ===== TOTAL BUNKERING EVENTS =====
    public static int getBunkeringCount() {
        return getCount("SELECT COUNT(*) FROM IBSS_BunkeringEvents");
    }

    // ===== TOTAL CONSUMPTION RECORDS =====
    public static int getConsumptionCount() {
        return getCount("SELECT COUNT(*) FROM IBSS_ConsumptionRecords");
    }

    // ===== COMMON COUNT METHOD =====
    private static int getCount(String sql) {
        int count = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}
