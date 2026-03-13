package com.sushil.accounts.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sushil.accounts.entity.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

    Optional<Customer> findByMobileNumber(String mobileNumber);
}
