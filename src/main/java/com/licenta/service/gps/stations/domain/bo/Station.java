package com.licenta.service.gps.stations.domain.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import javax.persistence.*;
import java.io.Serializable;
@Entity
@Table(name="statii")
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cod;
    private String localitate;
    private Float lat;
    private Float lng;
    private String gps_glonass_galileo;
    private String type;
    private String cale;
    private String status;
    private Long retele_id;


//    @ManyToOne
//    @JoinColumn(name="retele_id", nullable = false)
//    private Network network;
//
    public Station() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocalitate() {
        return localitate;
    }

    public void setLocalitate(String localitate) {
        this.localitate = localitate;
    }

    public String getGps_glonass_galileo() {
        return gps_glonass_galileo;
    }

    public String getCale() {
        return cale;
    }

    public void setCale(String cale) {
        this.cale = cale;
    }

    public void setGps_glonass_galileo(String gps_glonass_galileo) {
        this.gps_glonass_galileo = gps_glonass_galileo;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public Float getLat() {
        return lat;
    }

    public void setLat(Float lat) {
        this.lat = lat;
    }

    public Float getLng() {
        return lng;
    }

    public void setLng(Float lng) {
        this.lng = lng;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getRetele_id() {
        return retele_id;
    }

    public void setRetele_id(Long retele_id) {
        this.retele_id = retele_id;
    }


}

