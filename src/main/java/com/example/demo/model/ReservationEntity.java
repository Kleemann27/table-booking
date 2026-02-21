package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private TableEntity table;

    private int partySize;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Long getId() { return id; }
    public TableEntity getTable() { return table; }
    public int getPartySize() { return partySize; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }

    public void setTable(TableEntity table) { this.table = table; }
    public void setPartySize(int partySize) { this.partySize = partySize; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}