package com.ibss.bean;

import com.ibss.dao.SupplierDAO;
import com.ibss.model.Supplier;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name="supplierBean")
@RequestScoped
public class SupplierBean {

    public List<Supplier> getSuppliers() {
        return SupplierDAO.getAll();
    }
}
