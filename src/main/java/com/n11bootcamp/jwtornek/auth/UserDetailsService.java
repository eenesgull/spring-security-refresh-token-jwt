package com.n11bootcamp.jwtornek.auth;

import com.n11bootcamp.jwtornek.entity.AppUser;
import com.n11bootcamp.jwtornek.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {

        if (appUserRepository.findByUsername("enesgul").isEmpty()) {
            AppUser defaultUser = new AppUser();
            defaultUser.setUsername("enesgul");
            defaultUser.setPassword(passwordEncoder.encode("123"));

            appUserRepository.save(defaultUser); // İşte bu satır "INSERT INTO app_users..." SQL'ini çalıştırır!
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AppUser appUser = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Veritabanında kullanıcı bulunamadı: " + username));

        return new User(appUser.getUsername(), appUser.getPassword(), new ArrayList<>());
    }
}