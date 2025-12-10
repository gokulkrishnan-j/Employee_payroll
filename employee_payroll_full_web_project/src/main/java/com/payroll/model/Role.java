package com.payroll.model;

public class Role {
    private int id;
    private String name;
    private double juniorMin;
    private double juniorMax;
    private double experiencedMin;
    private double experiencedMax;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getJuniorMin() {
        return juniorMin;
    }
    public void setJuniorMin(double juniorMin) {
        this.juniorMin = juniorMin;
    }

    public double getJuniorMax() {
        return juniorMax;
    }
    public void setJuniorMax(double juniorMax) {
        this.juniorMax = juniorMax;
    }

    public double getExperiencedMin() {
        return experiencedMin;
    }
    public void setExperiencedMin(double experiencedMin) {
        this.experiencedMin = experiencedMin;
    }

    public double getExperiencedMax() {
        return experiencedMax;
    }
    public void setExperiencedMax(double experiencedMax) {
        this.experiencedMax = experiencedMax;
    }
}
