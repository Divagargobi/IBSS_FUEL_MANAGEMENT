
package com.ibss.bean;

import com.ibss.dao.DashboardDAO;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

@ManagedBean(name = "dashboardBean")
@RequestScoped
public class DashboardBean {

    private int totalVessels;
    private int totalBunkering;
    private int totalConsumption;

    public DashboardBean() {
        totalVessels = DashboardDAO.getVesselCount();
        totalBunkering = DashboardDAO.getBunkeringCount();
        totalConsumption = DashboardDAO.getConsumptionCount();
    }

    public int getTotalVessels() {
        return totalVessels;
    }

    public int getTotalBunkering() {
        return totalBunkering;
    }

    public int getTotalConsumption() {
        return totalConsumption;
    }
}