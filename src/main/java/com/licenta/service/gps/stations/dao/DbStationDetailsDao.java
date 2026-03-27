package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.StationDetails;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbStationDetailsDao extends SqlSessionDaoSupport implements StationDetailsDao {

    public DbStationDetailsDao(SqlSessionFactory sqlSessionFactory) {
        setSqlSessionFactory(sqlSessionFactory);
    }

    @Override
    public List<StationDetails> findLinkStationDetails(String cod){
        System.out.println(cod);
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.StationDetailsDao.findLinkStationDetails","%" + cod + "%");
    }

}
