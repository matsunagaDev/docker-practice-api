package com.example.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.api.entities.GreetingEntity;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public interface GreetingRepository extends JpaRepository<GreetingEntity, String> {
  GreetingEntity findFirstByLang(String lang);
}