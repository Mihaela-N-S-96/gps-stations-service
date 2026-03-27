package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Station;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

@Repository
public class DbStationDao extends SqlSessionDaoSupport implements StationDao {

    public DbStationDao(SqlSessionFactory sqlSessionFactory) {
        setSqlSessionFactory(sqlSessionFactory);
    }

    @Resource
    private SqlSessionFactory sqlSessionFactory;
    String fileContent;

    @Override
    public List<Station> findAll() {
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.StationDao.findAll");
    }

    @Override
    public Station findOneByCode(String code) { //da calea

        return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.StationDao.findOneByCode", "%" + code + "%");
    }

    @Override
    public void insert(Station station){
        SqlSession os = sqlSessionFactory.openSession();
        os.insert("com.licenta.service.gps.stations.dao.StationDao.insert", station);
        os.close();
    }

    @Override
    public String findFile(String cale) {
 //        cale = cale.replace('\\', '/');  //pentru local
        try {

            File file = new File(cale + ".log");
            Scanner fileScanner = new Scanner(file);
            this.fileContent = null ;
            while (fileScanner.hasNextLine()) {
                fileContent += fileScanner.nextLine() + "\n";
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error occurred on file reading.");

        }
        return fileContent;
    }

    @Override
    public void update(Station station){
        SqlSession os = sqlSessionFactory.openSession();
        System.out.println(station.getCod());
        System.out.println(station.getStatus());
        System.out.println(station.getGps_glonass_galileo());
        System.out.println(station.getCale());
        os.update("com.licenta.service.gps.stations.dao.StationDao.update", station);
        os.close();
    }

    @Override
    public Station findAllByCode(String code){
        System.out.println(code);
        return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.StationDao.findAllByCod", "%" + code + "%");
    }

    @Override
    public List<String> selectDistinctYear(){
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.StationDao.selectDistinctYear");
    }


}

