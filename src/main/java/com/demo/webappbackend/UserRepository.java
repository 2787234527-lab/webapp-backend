package com.demo.webappbackend; // 确认包名正确

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // 可选，JpaRepository默认会被Spring识别
public interface UserRepository extends JpaRepository<User, Long> {
    // User同一包，无需导入，直接使用
}