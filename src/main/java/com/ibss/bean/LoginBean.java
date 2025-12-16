package com.ibss.bean;

import com.ibss.dao.UserDAO;
import com.ibss.model.User;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import java.io.Serializable;

@ManagedBean(name = "loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private String username;
    private String password;
    private User loggedInUser;

    public String login() {

        loggedInUser = UserDAO.validate(username, password);

        if (loggedInUser != null) {

            HttpSession session = (HttpSession)
                    FacesContext.getCurrentInstance()
                            .getExternalContext()
                            .getSession(true);

            session.setAttribute("user", loggedInUser);

            return "/index.xhtml?faces-redirect=true";
        }

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Invalid username or password",
                        null
                )
        );
        return null;
    }

    public String logout() {
        FacesContext.getCurrentInstance()
                .getExternalContext()
                .invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isAdmin() {
        return loggedInUser != null &&
                "ADMIN".equalsIgnoreCase(loggedInUser.getRole());
    }

    public boolean isUser() {
        return loggedInUser != null &&
                "USER".equalsIgnoreCase(loggedInUser.getRole());
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
