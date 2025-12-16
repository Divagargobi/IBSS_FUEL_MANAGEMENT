package com.ibss.dao;

import com.ibss.util.DBUtil;

import javax.faces.model.SelectItem;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FuelTypeDAO {

    public static List<SelectItem> getFuelItems() {

        List<SelectItem> list = new ArrayList<>();

        String sql = "SELECT FuelTypeID, FuelName FROM IBSS_FuelTypes";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new SelectItem(
                        rs.getInt("FuelTypeID"),
                        rs.getString("FuelName")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Backwards-compatible alias used by ConsumptionBean
    public static List<SelectItem> getFuelTypeItems() {
        return getFuelItems();
    }
}
