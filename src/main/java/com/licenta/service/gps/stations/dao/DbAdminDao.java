package com.licenta.service.gps.stations.dao;

import com.licenta.service.gps.stations.domain.bo.Admin;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;

@Repository
public class DbAdminDao extends SqlSessionDaoSupport implements AdminDao {

    @Resource
    private SqlSessionFactory sqlSessionFactory;

    public DbAdminDao(SqlSessionFactory sqlSessionFactory) {
        setSqlSessionFactory(sqlSessionFactory);
    }

    @Override
    public Admin findByUserName(Admin admin) { //find admin by email

        return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.AdminDao.findByUserName", "%" + admin.getUsername() + "%");

    }

    @Override
    public void insert(Admin admin) { //new admin
        SqlSession os = sqlSessionFactory.openSession();
        if (admin != null)
            os.insert("com.licenta.service.gps.stations.dao.AdminDao.adminInsert", admin);
        os.close();
    }
}
