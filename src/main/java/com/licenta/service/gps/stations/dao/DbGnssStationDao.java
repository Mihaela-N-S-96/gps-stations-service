package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.GnssStation;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbGnssStationDao extends SqlSessionDaoSupport implements GnssStationDao {


    public DbGnssStationDao(SqlSessionFactory sqlSessionFactory) {
        setSqlSessionFactory(sqlSessionFactory);
    }

    @Override
    public List<String> findAllByCode(GnssStation gnssStation){

        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.GnssStationDao.gnssSelectByCode", gnssStation);    }

}
