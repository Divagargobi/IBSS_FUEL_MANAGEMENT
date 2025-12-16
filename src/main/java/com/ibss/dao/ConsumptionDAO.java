package com.ibss.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ibss.model.Consumption;
import com.ibss.util.DBUtil;

public class ConsumptionDAO {

    // ================= SAVE =================
    public static boolean save(Consumption c) {

        String fuelSql =
                "SELECT FuelOnboard FROM IBSS_Vessels WHERE VesselID = ?";

        String insertSql =
                "INSERT INTO IBSS_ConsumptionRecords " +
                "(VesselID, VoyageID, FuelTypeID, ConsumptionQty, ReportedBy, Remarks) " +
                "VALUES (?,?,?,?,?,?)";

        String updateFuelSql =
                "UPDATE IBSS_Vessels SET FuelOnboard = FuelOnboard - ? WHERE VesselID = ?";

        try (Connection con = DBUtil.getConnection()) {

            con.setAutoCommit(false);

            BigDecimal fuelOnboard = BigDecimal.ZERO;

            // 🔎 CHECK CURRENT FUEL
            try (PreparedStatement ps = con.prepareStatement(fuelSql)) {
                ps.setInt(1, c.getVesselID());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    fuelOnboard = rs.getBigDecimal("FuelOnboard");
                }
            }

            // ❌ VALIDATION
            if (fuelOnboard.compareTo(c.getConsumptionQty()) < 0) {
                con.rollback();
                return false;
            }

            // ✅ INSERT CONSUMPTION
            try (PreparedStatement ps1 = con.prepareStatement(insertSql);
                 PreparedStatement ps2 = con.prepareStatement(updateFuelSql)) {

                ps1.setInt(1, c.getVesselID());
                ps1.setInt(2, c.getVoyageID());
                ps1.setInt(3, c.getFuelTypeID());
                ps1.setBigDecimal(4, c.getConsumptionQty());
                ps1.setString(5, c.getReportedBy());
                ps1.setString(6, c.getRemarks());
                ps1.executeUpdate();

                ps2.setBigDecimal(1, c.getConsumptionQty());
                ps2.setInt(2, c.getVesselID());
                ps2.executeUpdate();

                con.commit();
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= LIST ALL =================
    public static List<Consumption> getAll() {

        List<Consumption> list = new ArrayList<>();

        String sql =
                "SELECT c.ConsumptionID, v.VesselName, f.FuelName, " +
                "c.ConsumptionQty, c.ConsumptionDate, c.ReportedBy, c.Remarks " +
                "FROM IBSS_ConsumptionRecords c " +
                "JOIN IBSS_Vessels v ON c.VesselID = v.VesselID " +
                "JOIN IBSS_FuelTypes f ON c.FuelTypeID = f.FuelTypeID " +
                "ORDER BY c.ConsumptionDate DESC";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Consumption c = new Consumption();
                c.setId(rs.getInt("ConsumptionID"));
                c.setVesselName(rs.getString("VesselName"));
                c.setFuelName(rs.getString("FuelName"));
                c.setConsumptionQty(rs.getBigDecimal("ConsumptionQty"));
                c.setConsumptionDate(rs.getTimestamp("ConsumptionDate"));
                c.setReportedBy(rs.getString("ReportedBy"));
                c.setRemarks(rs.getString("Remarks"));
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= DELETE =================
    public static void delete(int id) {

        String selectSql =
                "SELECT VesselID, ConsumptionQty FROM IBSS_ConsumptionRecords WHERE ConsumptionID = ?";

        String deleteSql =
                "DELETE FROM IBSS_ConsumptionRecords WHERE ConsumptionID = ?";

        String updateFuelSql =
                "UPDATE IBSS_Vessels SET FuelOnboard = FuelOnboard + ? WHERE VesselID = ?";

        try (Connection con = DBUtil.getConnection()) {

            con.setAutoCommit(false);

            int vesselID = 0;
            BigDecimal qty = BigDecimal.ZERO;

            try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    vesselID = rs.getInt("VesselID");
                    qty = rs.getBigDecimal("ConsumptionQty");
                }
            }

            try (PreparedStatement ps1 = con.prepareStatement(deleteSql);
                 PreparedStatement ps2 = con.prepareStatement(updateFuelSql)) {

                ps1.setInt(1, id);
                ps1.executeUpdate();

                ps2.setBigDecimal(1, qty);
                ps2.setInt(2, vesselID);
                ps2.executeUpdate();

                con.commit();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static BigDecimal getFuelOnboard(int vesselID) {

        String sql = "SELECT FuelOnboard FROM IBSS_Vessels WHERE VesselID = ?";
        BigDecimal fuel = BigDecimal.ZERO;
    
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
    
            ps.setInt(1, vesselID);
            ResultSet rs = ps.executeQuery();
    
            if (rs.next()) {
                fuel = rs.getBigDecimal("FuelOnboard");
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return fuel;
    }
    
}
