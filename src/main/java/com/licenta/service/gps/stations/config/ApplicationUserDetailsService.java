//package com.licenta.services.gps.stations.config;
//import com.licenta.services.gps.stations.dao.AdminDao;
//import com.licenta.services.gps.stations.domain.bo.Admin;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import static java.util.Collections.emptyList;
//
//@Service
//public class ApplicationUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private AdminDao adminDao;
//    private Admin applicationUser;
//
//    ApplicationUserDetailsService(AdminDao adminDao) {
//        this.adminDao = adminDao;
//
//    }
//
//    @Override
//      public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//    applicationUser = new Admin();
//
//        applicationUser.setPassword(adminDao.findByUsername(username).getPassword()) ;
//        applicationUser.setUsername(username);
//
//        System.out.println("user--->>>"+applicationUser.getUsername());
//        System.out.println("pass--->>>"+applicationUser.getPassword());
//
//
//        if (applicationUser == null) {
//
//            throw new UsernameNotFoundException(username);
//        }
//        return  new User(applicationUser.getUsername(),applicationUser.getPassword(), emptyList());
//    }
//}
