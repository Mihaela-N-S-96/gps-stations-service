//package com.licenta.services.gps.stations.config;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.licenta.services.gps.stations.domain.bo.Admin;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.security.Key;
//import java.util.ArrayList;
//import java.util.Date;
//
//import static com.licenta.services.gps.stations.config.SecurityConstants.EXPIRATION_TIME;
//import static com.licenta.services.gps.stations.config.SecurityConstants.KEY;
//
//public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter {
//    private AuthenticationManager authenticationManager;
//
//    public AuthenticationFilter(AuthenticationManager authenticationManager) {
//        this.authenticationManager = authenticationManager;
//    }
//
//    @Override
//    public Authentication attemptAuthentication(HttpServletRequest req,
//                                                HttpServletResponse res) throws AuthenticationException {
//        try {
//            Admin applicationUser = new ObjectMapper().readValue(req.getInputStream(), Admin.class);
//System.out.println(applicationUser.getUsername()+"--"+ applicationUser.getPassword());
//            return authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(applicationUser.getUsername(),
//                            applicationUser.getPassword(),
//                            new ArrayList<>()));
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Override
//    protected void successfulAuthentication(HttpServletRequest req, HttpServletResponse res, FilterChain chain,
//                                            Authentication auth) throws IOException, ServletException {
//System.out.println("ajuns si aici");
//        Date exp = new Date(System.currentTimeMillis() + EXPIRATION_TIME);
//        Key key = Keys.hmacShaKeyFor(KEY.getBytes());
//        Claims claims = Jwts.claims().setSubject(((User) auth.getPrincipal()).getUsername());
//
//        String token = Jwts.builder().setClaims(claims).signWith( SignatureAlgorithm.HS512, key).setExpiration(exp).compact();
//
//        res.addHeader("token", token);
//        System.out.println(token);
//
//
//    }
//}
