package ccom.ganesh.dtodemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ccom.ganesh.dtodemo.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
