package com.lofijeff.enteties;

public class Dwarf {

  private char symbol;
  private double shield;
  private double heal;
  private double punch;
  private boolean cursed;

  public Dwarf() {

  }

  public Dwarf(char symbol, double shield, double heal, double punch, boolean cursed) {
    this.symbol = symbol;
    this.shield = shield;
    this.heal = heal;
    this.punch = punch;
    this.cursed = cursed;
  }

  public char getSymbol() {
    return symbol;
  }

  public void setSymbol(char symbol) {
    this.symbol = symbol;
  }

  public double getShield() {
    return shield;
  }

  public void setShield(double shield) {
    this.shield = shield;
  }

  public double getHeal() {
    return heal;
  }

  public void setHeal(double heal) {
    this.heal = heal;
  }

  public double getPunch() {
    return punch;
  }

  public void setPunch(double punch) {
    this.punch = punch;
  }

  public boolean isCursed() {
    return cursed;
  }

  public void setCursed(boolean cursed) {
    this.cursed = cursed;
  }

}
