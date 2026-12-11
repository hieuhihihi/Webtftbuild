package com.example.webtft.repository;

import com.example.webtft.entity.TeamComp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeamCompRepository extends JpaRepository<TeamComp, Long> {
    // Hỗ trợ tìm kiếm đội hình theo tên
    List<TeamComp> findByNameContainingIgnoreCase(String keyword);
}