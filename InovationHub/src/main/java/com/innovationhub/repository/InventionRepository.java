package com.innovationhub.repository;



import com.innovationhub.entity.Invention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventionRepository extends JpaRepository<Invention, Long> {

}
