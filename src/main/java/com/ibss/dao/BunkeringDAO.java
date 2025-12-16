package com.ibss.dao;

import com.ibss.model.BunkeringEvent;
import com.ibss.util.DBUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BunkeringDAO {

    public static List<BunkeringEvent> getAll() {

        List<BunkeringEvent> list = new ArrayList<>();

        String sql =
            "SELECT v.VesselName, f.FuelName, b.Quantity, b.Port, b.BunkerDate " +
            "FROM IBSS_BunkeringEvents b " +
            "JOIN IBSS_Vessels v ON b.VesselID = v.VesselID " +
            "JOIN IBSS_FuelTypes f ON b.FuelTypeID = f.FuelTypeID " +
            "ORDER BY b.BunkerDate DESC";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                BunkeringEvent be = new BunkeringEvent();
                be.setVesselName(rs.getString("VesselName"));
                be.setFuelName(rs.getString("FuelName"));
                be.setQuantity(rs.getBigDecimal("Quantity"));
                be.setPort(rs.getString("Port"));
                be.setBunkerDate(rs.getDate("BunkerDate"));

                list.add(be);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
