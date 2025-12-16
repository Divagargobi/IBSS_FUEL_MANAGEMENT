package com.ibss.bean;

import com.ibss.util.DBUtil;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.bar.BarChartDataSet;
import org.primefaces.model.charts.bar.BarChartModel;
import org.primefaces.model.charts.line.LineChartDataSet;
import org.primefaces.model.charts.line.LineChartModel;
import org.primefaces.model.charts.pie.PieChartDataSet;
import org.primefaces.model.charts.pie.PieChartModel;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@ManagedBean(name = "dashboardChartBean")
@RequestScoped
public class DashboardChartBean {

    private BarChartModel fuelBalanceChart;
    private PieChartModel consumptionPieChart;
    private LineChartModel bunkeringLineChart;

    @PostConstruct
    public void init() {
        createFuelBalanceChart();
        createConsumptionPieChart();
        createBunkeringLineChart();
    }

    // ===== BAR CHART =====
    private void createFuelBalanceChart() {

        fuelBalanceChart = new BarChartModel();
        ChartData data = new ChartData();
        BarChartDataSet dataSet = new BarChartDataSet();

        List<Number> values = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        String sql =
            "SELECT v.VesselName, " +
            "ISNULL(SUM(b.Quantity),0) - ISNULL(SUM(c.ConsumptionQty),0) AS FuelBalance " +
            "FROM IBSS_Vessels v " +
            "LEFT JOIN IBSS_BunkeringEvents b ON v.VesselID = b.VesselID " +
            "LEFT JOIN IBSS_ConsumptionRecords c ON v.VesselID = c.VesselID " +
            "GROUP BY v.VesselName";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                labels.add(rs.getString("VesselName"));
                values.add(rs.getDouble("FuelBalance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        dataSet.setLabel("Fuel Balance (MT)");
        dataSet.setData(values);
        dataSet.setBackgroundColor("rgba(75,0,110,0.6)");

        data.addChartDataSet(dataSet);
        data.setLabels(labels);

        fuelBalanceChart.setData(data);
    }

    // ===== PIE CHART =====
    private void createConsumptionPieChart() {

        consumptionPieChart = new PieChartModel();
        ChartData data = new ChartData();
        PieChartDataSet dataSet = new PieChartDataSet();

        List<Number> values = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        String sql =
            "SELECT f.FuelName, SUM(c.ConsumptionQty) AS TotalQty " +
            "FROM IBSS_ConsumptionRecords c " +
            "JOIN IBSS_FuelTypes f ON c.FuelTypeID = f.FuelTypeID " +
            "GROUP BY f.FuelName";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                labels.add(rs.getString("FuelName"));
                values.add(rs.getDouble("TotalQty"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        dataSet.setData(values);
        dataSet.setBackgroundColor(
            Arrays.asList("#7f00ff", "#ff007a", "#00bcd4", "#ffc107")
        );

        data.addChartDataSet(dataSet);
        data.setLabels(labels);

        consumptionPieChart.setData(data);
    }

    // ===== LINE CHART =====
    private void createBunkeringLineChart() {

        bunkeringLineChart = new LineChartModel();
        ChartData data = new ChartData();
        LineChartDataSet dataSet = new LineChartDataSet();

        List<Object> values = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        String sql =
            "SELECT CONVERT(date, BunkerDate) AS Dt, SUM(Quantity) AS Qty " +
            "FROM IBSS_BunkeringEvents " +
            "GROUP BY CONVERT(date, BunkerDate) " +
            "ORDER BY Dt";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                labels.add(rs.getString("Dt"));
                values.add(rs.getDouble("Qty"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        dataSet.setLabel("Bunkering Quantity (MT)");
        dataSet.setData(values);
        dataSet.setFill(false);
        dataSet.setBorderColor("#4b006e");

        data.addChartDataSet(dataSet);
        data.setLabels(labels);

        bunkeringLineChart.setData(data);
    }

    public BarChartModel getFuelBalanceChart() {
        return fuelBalanceChart;
    }

    public PieChartModel getConsumptionPieChart() {
        return consumptionPieChart;
    }

    public LineChartModel getBunkeringLineChart() {
        return bunkeringLineChart;
    }
}
