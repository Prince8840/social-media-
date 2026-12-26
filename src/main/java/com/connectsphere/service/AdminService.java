package com.connectsphere.service;

import com.connectsphere.dto.AdminStatsDto;
import com.connectsphere.dto.AdminUserDto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    AdminStatsDto getPlatformStats();
    Page<AdminUserDto> getAllUsers(Pageable pageable);
    void toggleUserStatus(Long userId);
    void toggleUserLock(Long userId);
    void deleteUser(Long userId);
}
