package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Network;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbNetworkDao extends SqlSessionDaoSupport implements NetworkDao {

    public DbNetworkDao(SqlSessionFactory sqlSessionFactory) { // Constructor
        setSqlSessionFactory(sqlSessionFactory); // Functie apelata in constructor
    }

    @Override
    public List<Network> findAll() {
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.NetworkDao.findAll");
    }

    @Override
    public List<Network> findJustNetwork() {
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.NetworkDao.findJustNetwork");
    }


}
