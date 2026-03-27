package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Download;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class DbDownloadDao extends SqlSessionDaoSupport implements DownloadDao{
    public DbDownloadDao(SqlSessionFactory sqlSessionFactory) { // Constructor
        setSqlSessionFactory(sqlSessionFactory); // Functie apelata in constructor
    }

    @Resource
    private SqlSessionFactory sqlSessionFactory;


    @Override
    public List<Download> findByYear(String year) { //pentru grafice
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.DownloadDao.findByYear", "%"+ year+"%");
    }

    @Override
    public List<Download> findAll() { //pentru grafice
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.DownloadDao.findAll");
    }

    @Override
    public void insert(Download download){
        SqlSession os = sqlSessionFactory.openSession();

        System.out.println(download.getEmail());
        System.out.println(download.getCod());
        System.out.println(download.getData_fin_statie());

        os.insert("com.licenta.service.gps.stations.dao.DownloadDao.insertRequest", download);
        os.close();
    }

    @Override
    public List<Download> selectByYear(String year){
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.DownloadDao.findAllByYear", "%"+ year+"%");
    }

    @Override
    public List<String> selectDistinctYear(){
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.DownloadDao.selectDistinctYear");
    }

    @Override
    public List<Download> selectDisponibilityByMonthAndYear(String year) { //da calea
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.DownloadDao.selectDateMapByMonthAndYear", "%"+year+"%");
    }
}
