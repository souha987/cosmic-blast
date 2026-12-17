package com.cosmicblast.config;

public class GameLevelConfig {

    private String name;
    private String color;
    private int waves;
    private int rows;
    private int cols;
    private double spd;
    private int drop;
    private double shootP;
    private double kamiP;
    private int bossHP;
    private int lives;
    private int wdecay;
    private double bulletSpd;
    private double aimRatio;
    private int escortCount;

    public GameLevelConfig() {
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getWaves() {
        return waves;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public double getSpd() {
        return spd;
    }

    public int getDrop() {
        return drop;
    }

    public double getShootP() {
        return shootP;
    }

    public double getKamiP() {
        return kamiP;
    }

    public int getBossHP() {
        return bossHP;
    }

    public int getLives() {
        return lives;
    }

    public int getWdecay() {
        return wdecay;
    }

    public double getBulletSpd() {
        return bulletSpd;
    }

    public double getAimRatio() {
        return aimRatio;
    }

    public int getEscortCount() {
        return escortCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setWaves(int waves) {
        this.waves = waves;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public void setSpd(double spd) {
        this.spd = spd;
    }

    public void setDrop(int drop) {
        this.drop = drop;
    }

    public void setShootP(double shootP) {
        this.shootP = shootP;
    }

    public void setKamiP(double kamiP) {
        this.kamiP = kamiP;
    }

    public void setBossHP(int bossHP) {
        this.bossHP = bossHP;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void setWdecay(int wdecay) {
        this.wdecay = wdecay;
    }

    public void setBulletSpd(double bulletSpd) {
        this.bulletSpd = bulletSpd;
    }

    public void setAimRatio(double aimRatio) {
        this.aimRatio = aimRatio;
    }

    public void setEscortCount(int escortCount) {
        this.escortCount = escortCount;
    }
}