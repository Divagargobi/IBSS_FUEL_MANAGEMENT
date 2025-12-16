package com.ibss.dao;

import com.ibss.model.FuelCostReport;
import com.ibss.util.DBUtil;
import java.sql.*;
import java.util.*;

public class CostReportDAO {

    public static List<FuelCostReport> getFuelCostReport() {

        List<FuelCostReport> list = new ArrayList<>();

        String sql =
            "SELECT v.VesselName, f.FuelName, c.ConsumptionQty, " +
            "r.PricePerMT, (c.ConsumptionQty * r.PricePerMT) AS TotalCost " +
            "FROM IBSS_ConsumptionRecords c " +
            "JOIN IBSS_Vessels v ON c.VesselID = v.VesselID " +
            "JOIN IBSS_FuelTypes f ON c.FuelTypeID = f.FuelTypeID " +
            "JOIN IBSS_CostRates r ON r.FuelTypeID = c.FuelTypeID " +
            "WHERE c.ConsumptionDate BETWEEN r.EffectiveFrom " +
            "AND ISNULL(r.EffectiveTo, GETUTCDATE())";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                FuelCostReport r = new FuelCostReport();
                r.setVesselName(rs.getString("VesselName"));
                r.setFuelName(rs.getString("FuelName"));
                r.setConsumptionQty(rs.getBigDecimal("ConsumptionQty"));
                r.setPricePerMT(rs.getBigDecimal("PricePerMT"));
                r.setTotalCost(rs.getBigDecimal("TotalCost"));
                list.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
