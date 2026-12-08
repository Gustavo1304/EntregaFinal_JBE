package com.techlab.api_techlab.repository;

import com.techlab.api_techlab.model.Terapia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TerapiaRepository extends JpaRepository<Terapia, Integer> {

    List<Terapia> findByStockLessThan(int stock);

}