package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Post;
import com.licenta.service.gps.stations.domain.bo.Station;

import java.util.List;
import java.util.Optional;

public interface PostDao {

    List<Post> findAll();
    void insert(Post post);
    List<Post> findById(Long id);
     int delete(Long id);
     void update(Post post);
    Post findPathById(Long id);
    Post findPathFileById(Long id);
    Post findLinkById(Long id);


}
