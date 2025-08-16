package com.noize.mvp.logistic.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "routes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Route extends LogisticEntity {

    @Column(nullable = false, length = 128)
    private String startPoint;

    @Column(nullable = false, length = 128)
    private String endPoint;

    @ElementCollection
    @CollectionTable(name = "route_waypoints")
    private List<String> waypoints;

    @Column(nullable = false, name = "est_time")
    private Duration estimatedTime;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LocationHistory> locationHistories = new ArrayList<>();
}
