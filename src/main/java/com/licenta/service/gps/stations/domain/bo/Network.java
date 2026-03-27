package com.licenta.service.gps.stations.domain.bo;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

//@Entity
//@Table(name="retele")
public class Network {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String active;
    private Long retele_id;

    private List<Station> stations;

//    @OneToMany(mappedBy = "retele")
//    private Set<Station> stations;

//    public void setStations(Set<Station> stations) {
//        this.stations = stations;
//    }

    public Network() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActive() {
        return active;
    }

    public void setActive(String active) {
        this.active = active;
    }

    public List<Station> getStations() {
        return stations;
    }

    public void setStations(List<Station> stations) {
        this.stations = stations;
    }

    public Long getRetele_id() {
        return retele_id;
    }

    public void setRetele_id(Long retele_id) {
        this.retele_id = retele_id;
    }
}