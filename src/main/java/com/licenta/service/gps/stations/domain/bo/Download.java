package com.licenta.service.gps.stations.domain.bo;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;


public class Download {

    private Long id;
    private LocalDate data_efectuare_cerere;
    private LocalDate data_fin_statie;
    private LocalDate data_st_statie;
    private String email;
    private Long count_statii;
    private Long statii_id;
    private String cod;
    private String localitate;
    private Float lat;
    private Float lng;
    private Long luna;

    private List<Station>  stations;

    public Long getId() {
        return id;
    }

    public Long getCount_statii() {
        return count_statii;
    }

    public void setCount_statii(Long count_statii) {
        this.count_statii = count_statii;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData_efectuare_cerere() {
        return data_efectuare_cerere;
    }

    public void setData_efectuare_cerere(LocalDate data_efectuare_cerere) {
        this.data_efectuare_cerere = data_efectuare_cerere;
    }

    public LocalDate getData_fin_statie() {
        return data_fin_statie;
    }

    public void setData_fin_statie(LocalDate data_fin_statie) {
        this.data_fin_statie = data_fin_statie;
    }

    public LocalDate getData_st_statie() {
        return data_st_statie;
    }

    public void setData_st_statie(LocalDate data_st_statie) {
        this.data_st_statie = data_st_statie;
    }

    public List<Station> getStations() {
        return stations;
    }

    public void setStations(List<Station> stations) {
        this.stations = stations;
    }



    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getStatii_id() {
        return statii_id;
    }

    public void setStatii_id(Long statii_id) {
        this.statii_id = statii_id;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getLocalitate() {
        return localitate;
    }

    public void setLocalitate(String localitate) {
        this.localitate = localitate;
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

    public Long getLuna() {
        return luna;
    }

    public void setLuna(Long luna) {
        this.luna = luna;
    }
}
