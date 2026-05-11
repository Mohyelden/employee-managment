package com.example.employee_managment.Reposotries;

import com.example.employee_managment.entites.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserAccountRepo extends JpaRepository<UserAccount, UUID> {

    Optional<UserAccount> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdNot(String username, UUID id);

    boolean existsByEmployeeId(UUID employeeId);

    boolean existsByEmployeeIdAndIdNot(UUID employeeId, UUID id);
}