package com.ibss.bean;

import com.ibss.dao.CostReportDAO;
import com.ibss.model.FuelCostReport;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name ="costReportBean")
@RequestScoped
public class CostReportBean {

    public List<FuelCostReport> getCostReport() {
        return CostReportDAO.getFuelCostReport();
    }
}
