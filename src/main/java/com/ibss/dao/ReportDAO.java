package com.ibss.dao;

import com.ibss.model.Vessel;
import com.ibss.util.DBUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    public static List<Vessel> getFuelBalance() {

        List<Vessel> list = new ArrayList<>();

        String sql = "SELECT VesselID, VesselName, FuelOnboard, Capacity FROM IBSS_Vessels";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vessel v = new Vessel();
                v.setVesselID(rs.getInt("VesselID"));
                v.setVesselName(rs.getString("VesselName"));
                v.setFuelBalance(rs.getBigDecimal("FuelOnboard"));
                v.setCapacity(rs.getBigDecimal("Capacity"));
                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
