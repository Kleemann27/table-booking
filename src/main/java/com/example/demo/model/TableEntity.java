package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_tables")
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int seats;

    @Enumerated(EnumType.STRING)
    private Zone zone;

    private boolean windowSeat;
    private boolean accessible;
    private boolean nearPlayArea;

    // Lihtne saaliplaani positsioon
    private int x;
    private int y;

    public Long getId() { return id; }
    public int getSeats() { return seats; }
    public Zone getZone() { return zone; }
    public boolean isWindowSeat() { return windowSeat; }
    public boolean isAccessible() { return accessible; }
    public boolean isNearPlayArea() { return nearPlayArea; }
    public int getX() { return x; }
    public int getY() { return y; }

    public void setSeats(int seats) { this.seats = seats; }
    public void setZone(Zone zone) { this.zone = zone; }
    public void setWindowSeat(boolean windowSeat) { this.windowSeat = windowSeat; }
    public void setAccessible(boolean accessible) { this.accessible = accessible; }
    public void setNearPlayArea(boolean nearPlayArea) { this.nearPlayArea = nearPlayArea; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}