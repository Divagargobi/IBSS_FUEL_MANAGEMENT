package com.ibss.dao;

import com.ibss.model.Vessel;
import com.ibss.util.DBUtil;

import javax.faces.model.SelectItem;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VesselDAO {

    // ===== DROPDOWN =====
    public static List<SelectItem> getVesselItems() {

        List<SelectItem> list = new ArrayList<>();
        String sql = "SELECT VesselID, VesselName FROM IBSS_Vessels";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new SelectItem(
                        rs.getInt("VesselID"),
                        rs.getString("VesselName")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ===== GET ALL =====
    public static List<Vessel> getAll() {

        List<Vessel> list = new ArrayList<>();
        String sql =
            "SELECT VesselID, VesselName, IMO_Number, FuelOnboard, Capacity " +
            "FROM IBSS_Vessels";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

         

            while (rs.next()) {
                Vessel v = new Vessel();
                v.setVesselID(rs.getInt("VesselID"));
                v.setVesselName(rs.getString("VesselName"));
                v.setImoNumber(rs.getString("IMO_Number"));
                v.setFuelBalance(rs.getBigDecimal("FuelOnboard"));
                v.setCapacity(rs.getBigDecimal("Capacity"));
                list.add(v);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ===== GET BY ID =====
    public static Vessel getById(int id) {

        Vessel v = null;
        String sql =
            "SELECT VesselID, VesselName, IMO_Number, FuelOnboard, Capacity " +
            "FROM IBSS_Vessels WHERE VesselID = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                v = new Vessel();
                v.setVesselID(rs.getInt("VesselID"));
                v.setVesselName(rs.getString("VesselName"));
                v.setImoNumber(rs.getString("IMO_Number"));
                v.setFuelBalance(rs.getBigDecimal("FuelOnboard"));
                v.setCapacity(rs.getBigDecimal("Capacity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return v;
    }

    // ===== SAVE =====
    public static void save(Vessel v) {

        String sql =
            "INSERT INTO IBSS_Vessels (VesselName, IMO_Number, FuelOnboard, Capacity) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getVesselName());
            ps.setString(2, v.getImoNumber());
            ps.setBigDecimal(3,
                v.getFuelBalance() != null ? v.getFuelBalance() : BigDecimal.ZERO);
            ps.setBigDecimal(4, v.getCapacity());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== UPDATE =====
    public static void update(Vessel v) {

        String sql =
            "UPDATE IBSS_Vessels SET VesselName=?, IMO_Number=?, Capacity=? WHERE VesselID=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getVesselName());
            ps.setString(2, v.getImoNumber());
            ps.setBigDecimal(3, v.getCapacity());
            ps.setInt(4, v.getVesselID());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== DELETE (SAFE) =====
    public static void delete(int id) {

        String checkSql =
            "SELECT COUNT(*) FROM IBSS_BunkeringEvents WHERE VesselID = ?";
    
        String deleteSql =
            "DELETE FROM IBSS_Vessels WHERE VesselID = ?";
    
        try (Connection con = DBUtil.getConnection()) {
    
            // 1️⃣ Check usage
            try (PreparedStatement ps = con.prepareStatement(checkSql)) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                rs.next();
    
                if (rs.getInt(1) > 0) {
                    throw new RuntimeException(
                        "This vessel cannot be deleted because bunkering records exist."
                    );
                }
            }
    
            // 2️⃣ Delete vessel
            try (PreparedStatement ps = con.prepareStatement(deleteSql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
    
        } catch (RuntimeException e) {
            throw e; // important
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
