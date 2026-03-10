package com.example.Demo.demo.repository;

import com.example.Demo.demo.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository
        extends JpaRepository<Account, Integer> {
    Page<Account> findByUsernameContaining(String username, Pageable pageable);

    Page<Account> findByDepartmentDepartmentID(Integer departmentID, Pageable pageable);

    Page<Account> findByPositionPositionID(Integer positionID, Pageable pageable);

    List<Account> findByDepartment_DepartmentID(Integer departmentID);

    boolean existsByEmail(String email);
}