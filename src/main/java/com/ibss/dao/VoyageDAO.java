package com.ibss.dao;

import com.ibss.model.Voyage;
import com.ibss.util.DBUtil;

import javax.faces.model.SelectItem;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VoyageDAO {

    public static List<SelectItem> getVoyageItems() {

        List<SelectItem> list = new ArrayList<>();

        String sql =
                "SELECT VoyageID, VoyageName " +
                "FROM IBSS_Voyages " +
                "ORDER BY VoyageName";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new SelectItem(
                        rs.getInt("VoyageID"),
                        rs.getString("VoyageName")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ===== FETCH ALL VOYAGES FOR LISTING =====
    public static List<Voyage> getAll() {
        List<Voyage> voyages = new ArrayList<>();

        String sql =
                "SELECT VoyageID, VoyageName, StartDate, EndDate " +
                "FROM IBSS_Voyages " +
                "ORDER BY VoyageName";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Voyage v = new Voyage();
                v.setVoyageID(rs.getInt("VoyageID"));
                v.setVoyageName(rs.getString("VoyageName"));

                // These setters assume your Voyage model has them.
                // If not, adjust the mapping accordingly.
                try {
                    v.setStartDate(rs.getDate("StartDate"));
                    v.setEndDate(rs.getDate("EndDate"));
                } catch (Exception ignored) {
                    // If columns or setters are missing, ignore dates.
                }

                voyages.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return voyages;
    }

    // ===== SAVE A NEW VOYAGE =====
    public static void save(Voyage voyage) {
        String sql =
                "INSERT INTO IBSS_Voyages (VesselID, VoyageName, StartDate, EndDate) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, voyage.getVesselID());
            ps.setString(2, voyage.getVoyageName());
            ps.setDate(3, voyage.getStartDate() != null ? new Date(voyage.getStartDate().getTime()) : null);
            ps.setDate(4, voyage.getEndDate() != null ? new Date(voyage.getEndDate().getTime()) : null);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
