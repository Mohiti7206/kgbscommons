package com.ids.kgbs_commons.entities.DTO;

public class UserDTO {
    private Integer id;
    private String name;
    private String email;
    private boolean status;
    private Integer locationId;

    public UserDTO(Integer id, String name,
                   String email,
                   boolean status, Integer locationId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.status = status;
        this.locationId = locationId;
    }

    public UserDTO() {}

    // getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }
}
