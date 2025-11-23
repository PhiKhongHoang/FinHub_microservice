package com.finhub.profile_service.repository;

import com.finhub.profile_service.entity.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProfileCriteriaRepository {
    Page<Profile> search(String keyword, Boolean isActive, Pageable pageable);
}
