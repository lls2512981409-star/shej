package com.livestock.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
@Order(1)
public class DataMigrationRunner implements CommandLineRunner {

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        migrateStatusConvention();
    }

    private void migrateStatusConvention() {
        try {
            Integer adminStatus = jdbcTemplate.queryForObject(
                    "SELECT status FROM sys_user WHERE id = 1", Integer.class);
            if (adminStatus != null && adminStatus == 1) {
                log.info("Migrating status convention: 1=enabled -> 0=normal...");
                jdbcTemplate.update("UPDATE sys_user SET status = 0 WHERE status = 1");

                String[] tables = {
                        "base_farm", "base_livestock", "base_employee", "base_partner",
                        "base_dict_type", "sys_role"
                };
                for (String table : tables) {
                    try {
                        jdbcTemplate.update("UPDATE " + table + " SET status = (1 - status) WHERE deleted = 0");
                        jdbcTemplate.execute("ALTER TABLE " + table + " ALTER COLUMN status SET DEFAULT 0");
                    } catch (Exception e) {
                        log.warn("Skipped migration for table {}: {}", table, e.getMessage());
                    }
                }
                log.info("Status convention migration complete.");
            }
        } catch (Exception e) {
            log.warn("Status migration skipped: {}", e.getMessage());
        }
    }
}
