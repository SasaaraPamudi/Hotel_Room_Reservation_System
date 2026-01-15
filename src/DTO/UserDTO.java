package DTO;

import Role.Role;

public class UserDTO {
    private int userID;
    private String userName;
    private String password;
    private Role role;


    public UserDTO(int userID, String userName, String password, Role role) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.role = role;
    }
    
    public UserDTO() {
    	
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "UserDTO{" +
                "userID=" + userID +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                '}';
    }
}
