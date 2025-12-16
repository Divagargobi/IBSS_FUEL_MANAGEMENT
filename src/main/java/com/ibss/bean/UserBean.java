package com.ibss.bean;

import com.ibss.dao.UserDAO;
import com.ibss.util.PasswordUtil;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import javax.faces.application.FacesMessage;

@ManagedBean
@RequestScoped
public class UserBean {

    private String username;
    private String password;
    private String role;

    public String save() {

        // BCrypt hashing happens here
        String hashedPassword = PasswordUtil.hashPassword(password);

        boolean success = UserDAO.insertUser(username, hashedPassword, role);

        if (success) {
            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage("User created successfully")
            );
            return "/pages/userAdd.xhtml?faces-redirect=true";
        }

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                        "User already exists", null)
        );
        return null;
    }

    // getters & setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
