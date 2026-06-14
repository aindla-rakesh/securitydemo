package com.ss.sd.service;

import com.ss.sd.dto.CustomerRequest;
import com.ss.sd.entity.Customer;
import com.ss.sd.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService implements UserDetailsService {

    @Autowired
    public CustomerRepo customerRepo;

    @Autowired
    public BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private JWTService jwtService;

    public boolean saveCusteromer(CustomerRequest request) {
        String pwd=bCryptPasswordEncoder.encode(request.password());
        Customer cdetails=new Customer();
        cdetails.setName(request.name());
        cdetails.setEmail(request.email());
        cdetails.setAddress(request.address());
        cdetails.setRole(request.role());
        cdetails.setPhno(request.phno());
        cdetails.setPassword(pwd);
        Customer saved=customerRepo.save(cdetails);
           if(saved.getCid()!=null)
            return true;
        return false;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Customer customer = customerRepo.findByEmail(email);
        if (customer!=null) {
        return User.withUsername(customer.getEmail())
                .password(customer.getPassword())
                .roles(customer.getRole())
                .build();
        }
            throw  new UsernameNotFoundException("user not found  "+email);

    }

}
