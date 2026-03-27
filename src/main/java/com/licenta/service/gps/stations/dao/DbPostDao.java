package com.licenta.service.gps.stations.dao;


import com.licenta.service.gps.stations.domain.bo.Post;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class DbPostDao extends SqlSessionDaoSupport implements PostDao {

    public DbPostDao(SqlSessionFactory sqlSessionFactory) {
        setSqlSessionFactory(sqlSessionFactory);
    }

    @Resource
    private SqlSessionFactory sqlSessionFactory;


    @Override
    public List<Post> findAll(){
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.PostDao.findAll");
    }

    @Override
    public void insert(Post post){
        SqlSession os = sqlSessionFactory.openSession();

         os.insert("com.licenta.service.gps.stations.dao.PostDao.insert", post);
         os.close();
    }
 
    @Override
    public List<Post>  findById(Long id){
        return getSqlSession().selectList("com.licenta.service.gps.stations.dao.PostDao.findById", "%" + id + "%");
    }

    @Override
    public int  delete(Long id){
       return   getSqlSession().delete("com.licenta.service.gps.stations.dao.PostDao.delete", "%" + id + "%");
    }

    @Override //(Long id, String title, String body, String photo_path, String date_created)
    public void update(Post post){
        SqlSession os = sqlSessionFactory.openSession();
        if(post.getId()!=null)
            os.update("com.licenta.service.gps.stations.dao.PostDao.update", post);
            os.close();

    }

    @Override//intoarce calea unei imaginii tinand cont de id-ul ei
    public Post findPathById(Long id){
        System.out.println("============"+ id);

    return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.PostDao.findPathById", "%" + id + "%");
        }

    @Override//intoarce calea unei pdf tinand cont de id-ul ei
    public Post findPathFileById(Long id){
        System.out.println("============"+ id);

        return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.PostDao.findPathFileById", "%" + id + "%");
    }

    @Override//intoarce calea unui link tinand cont de id-ul ei
    public Post findLinkById(Long id){
        return getSqlSession().selectOne("com.licenta.service.gps.stations.dao.PostDao.findLinkById", "%" + id + "%");
    }




}
