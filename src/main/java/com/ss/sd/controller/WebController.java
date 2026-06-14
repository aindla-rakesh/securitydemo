package com.ss.sd.controller;

import com.ss.sd.dto.CustomerRequest;
import com.ss.sd.service.CustomerService;
import com.ss.sd.service.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private JWTService jwtService;


    @Autowired
    private AuthenticationManager authenticationManager;

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>");
        return new ResponseEntity<>("welcome to spring security", HttpStatus.OK);
    }


    @GetMapping("/register")
    public ResponseEntity<String> register(@RequestBody CustomerRequest customerRequest) {
        boolean flag=customerService.saveCusteromer(customerRequest);
        if(flag)
            return ResponseEntity.ok("customer registered successfully");
        return ResponseEntity.ok("failed........");
    }

    @PostMapping("/login")
    public  ResponseEntity<String> login(@RequestBody CustomerRequest customerRequest) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(customerRequest.email(), customerRequest.password());
        // verify login details valid or not by authentication manager
        try {
            Authentication authenticate = authenticationManager.authenticate(token);
            boolean status = authenticate.isAuthenticated();
            if (status)
                return jwtService.generatToken(customerRequest.email());
            else
                return new ResponseEntity<>("failed", HttpStatus.UNAUTHORIZED);
        }catch (Exception e){
            System.out.println(e.toString());
            return new ResponseEntity<>("failed-----??", HttpStatus.UNAUTHORIZED);
        }
    }



}