package com.ss.sd.repo;

import com.ss.sd.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo  extends JpaRepository<Customer,Long> {

    public  Customer findByEmail(String name);
}
