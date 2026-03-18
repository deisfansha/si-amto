package com.deisfansha.si_amto.repository;

import com.deisfansha.si_amto.model.RoleUsers;
import com.deisfansha.si_amto.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleUsersRepository extends JpaRepository<RoleUsers, Long> {

    List<RoleUsers> findByUserAndActiveTrue(User user);
}
