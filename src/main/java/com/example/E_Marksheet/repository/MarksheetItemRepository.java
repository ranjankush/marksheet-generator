package com.example.E_Marksheet.repository;

import com.example.E_Marksheet.model.MarksheetItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarksheetItemRepository extends JpaRepository<MarksheetItem, Long> {
}