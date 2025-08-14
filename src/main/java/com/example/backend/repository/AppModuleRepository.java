package com.example.backend.repository;

import com.example.backend.entity.AppModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppModuleRepository extends JpaRepository<AppModule, Long> {
    AppModule findByName(String name);
}
