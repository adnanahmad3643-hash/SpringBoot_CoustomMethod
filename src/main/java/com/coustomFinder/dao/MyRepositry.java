package com.coustomFinder.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.coustomFinder.Model.User;
public interface MyRepositry extends CrudRepository<User, Integer>{
	
public List<User> findByName(String name);
public List<User> findByNameAndMobileNo(String name, String mobileNo);
public List<User> findByNameStartingWith(String prefix);
public List<User> findByAgeLessThan(int age);
public List<User> findByNameEndingWith(String suffix);
public List<User> findByNameContaining(String words);
public List<User> findByNameLike(String likePattern);

@Query("select u from User u")
public List<User> getAllUser();


@Query("select u from User u where u.name = :n")
public List<User> getUserByName(@Param("n") String name);
}
