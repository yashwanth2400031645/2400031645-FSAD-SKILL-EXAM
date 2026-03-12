package com.klef.fsad.exam1;

import jakarta.persistence.*;

@Entity
@Table(name="transport_table")

public class Transport {

    @Id
    @Column(name="transport_id")
    private int id;

    @Column(name="name")
    private String name;

    @Column(name="date")
    private String date;

    @Column(name="status")
    private String status;

    @Column(name="source")
    private String source;

    @Column(name="destination")
    private String destination;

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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    @Override
    public String toString() {
        return "Transport [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + ", source=" + source + ", destination=" + destination + "]";
    }
}