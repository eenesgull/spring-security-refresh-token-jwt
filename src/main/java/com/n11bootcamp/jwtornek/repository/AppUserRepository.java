package com.n11bootcamp.jwtornek.repository;

import com.n11bootcamp.jwtornek.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // Kendi özel veritabanı sorgumuz: Kullanıcı adına göre veritabanında arama yap
    Optional<AppUser> findByUsername(String username);

}