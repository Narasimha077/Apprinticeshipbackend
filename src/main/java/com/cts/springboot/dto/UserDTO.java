package com.cts.springboot.dto;

import com.cts.springboot.model.User;

public class UserDTO {
    private Long userID;
    private String name;
    private String email;
    private String phone;
    private Long instituteID;
    private User.Role role;
    private User.UserStatus status;

    public UserDTO() {}

    public static UserDTO fromEntity(User u) {
        UserDTO dto = new UserDTO();
        dto.userID = u.getUserID();
        dto.name = u.getName();
        dto.email = u.getEmail();
        dto.phone = u.getPhone();
        dto.instituteID = u.getInstituteID();
        dto.role = u.getRole();
        dto.status = u.getStatus();
        return dto;
    }

    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Long getInstituteID() { return instituteID; }
    public void setInstituteID(Long instituteID) { this.instituteID = instituteID; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
    public User.UserStatus getStatus() { return status; }
    public void setStatus(User.UserStatus status) { this.status = status; }
}
