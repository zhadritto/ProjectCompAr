package com.confectionery.projectcompar.repository;
import com.example.bakerybackend.entity.CyberOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CyberOrderRepository extends JpaRepository<CyberOrder, Long> {}