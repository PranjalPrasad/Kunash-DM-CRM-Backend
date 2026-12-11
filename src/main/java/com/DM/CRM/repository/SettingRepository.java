package com.DM.CRM.repository;

import com.DM.CRM.entity.Setting;
import com.DM.CRM.enums.SettingSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SettingRepository extends JpaRepository<Setting, Long> {

    List<Setting> findBySection(SettingSection section);

    Optional<Setting> findBySectionAndSettingKey(SettingSection section, String settingKey);
}
