package com.ibss.dao;

import com.ibss.model.*;
import com.ibss.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommonDAO {

    public static List<Vessel> getVessels() {

        List<Vessel> list = new ArrayList<>();
        String sql = "SELECT VesselID, VesselName FROM IBSS_Vessels";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vessel v = new Vessel();
                v.setVesselID(rs.getInt("VesselID"));
                v.setVesselName(rs.getString("VesselName"));
                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static List<FuelType> getFuelTypes() {

        List<FuelType> list = new ArrayList<>();
        String sql = "SELECT FuelTypeID, FuelName FROM IBSS_FuelTypes";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                FuelType f = new FuelType();
                f.setFuelTypeID(rs.getInt("FuelTypeID"));
                f.setFuelName(rs.getString("FuelName"));
                list.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 NEW: VOYAGES BY VESSEL
    public static List<Voyage> getVoyagesByVessel(int vesselId) {

        List<Voyage> list = new ArrayList<>();

        String sql =
            "SELECT VoyageID, VoyageName FROM IBSS_Voyages WHERE VesselID=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vesselId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Voyage v = new Voyage();
                v.setVoyageID(rs.getInt("VoyageID"));
                v.setVoyageName(rs.getString("VoyageName"));
                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
