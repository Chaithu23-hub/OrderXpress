package com.orderxpress;

public class Team {
    private int teamId;
    private String role;  // Engineer, Supervisor, Labour
    private double pricePerDay;

    // Getters and setters
    public int getTeamId() { return teamId; }
    public void setTeamId(int teamId) { this.teamId = teamId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }
}
