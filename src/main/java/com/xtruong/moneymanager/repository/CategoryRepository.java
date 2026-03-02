package com.xtruong.moneymanager.repository;

import com.xtruong.moneymanager.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    //get list category by type(revenue or expenses)
    List<Category> findByType(String type);
}
