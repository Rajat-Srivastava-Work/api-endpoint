package com.coforge.config;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSchemaInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseSchemaInitializer.class);

    private final JdbcTemplate jdbcTemplate;

    public DatabaseSchemaInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void ensureCustomerIdAutoIncrement() {
        try {
            String columnExtra = jdbcTemplate.queryForObject("""
                    SELECT EXTRA
                    FROM information_schema.COLUMNS
                    WHERE TABLE_SCHEMA = DATABASE()
                      AND TABLE_NAME = 'customer'
                      AND COLUMN_NAME = 'customerid'
                    """, String.class);

            if (columnExtra != null && columnExtra.toLowerCase().contains("auto_increment")) {
                LOGGER.info("customer.customerid is already configured with AUTO_INCREMENT");
                return;
            }

            List<Map<String, Object>> foreignKeys = jdbcTemplate.queryForList("""
                    SELECT kcu.TABLE_NAME,
                           kcu.COLUMN_NAME,
                           kcu.CONSTRAINT_NAME,
                           rc.UPDATE_RULE,
                           rc.DELETE_RULE
                    FROM information_schema.KEY_COLUMN_USAGE kcu
                    LEFT JOIN information_schema.REFERENTIAL_CONSTRAINTS rc
                      ON rc.CONSTRAINT_SCHEMA = kcu.CONSTRAINT_SCHEMA
                     AND rc.CONSTRAINT_NAME = kcu.CONSTRAINT_NAME
                    WHERE kcu.CONSTRAINT_SCHEMA = DATABASE()
                      AND kcu.REFERENCED_TABLE_NAME = 'customer'
                      AND kcu.REFERENCED_COLUMN_NAME = 'customerid'
                    """);

            dropForeignKeys(foreignKeys);
            jdbcTemplate.execute("ALTER TABLE `customer` MODIFY COLUMN `customerid` BIGINT NOT NULL AUTO_INCREMENT");
            recreateForeignKeys(foreignKeys);

            LOGGER.info("Updated customer.customerid to AUTO_INCREMENT");
        } catch (DataAccessException ex) {
            LOGGER.warn("Could not verify AUTO_INCREMENT on customer.customerid: {}", ex.getMessage());
        }
    }

    private void dropForeignKeys(List<Map<String, Object>> foreignKeys) {
        for (Map<String, Object> foreignKey : foreignKeys) {
            String tableName = String.valueOf(foreignKey.get("TABLE_NAME"));
            String constraintName = String.valueOf(foreignKey.get("CONSTRAINT_NAME"));
            jdbcTemplate.execute("ALTER TABLE `" + tableName + "` DROP FOREIGN KEY `" + constraintName + "`");
        }
    }

    private void recreateForeignKeys(List<Map<String, Object>> foreignKeys) {
        for (Map<String, Object> foreignKey : foreignKeys) {
            String tableName = String.valueOf(foreignKey.get("TABLE_NAME"));
            String columnName = String.valueOf(foreignKey.get("COLUMN_NAME"));
            String constraintName = String.valueOf(foreignKey.get("CONSTRAINT_NAME"));
            String updateRule = normalizeRule(foreignKey.get("UPDATE_RULE"));
            String deleteRule = normalizeRule(foreignKey.get("DELETE_RULE"));

            jdbcTemplate.execute("ALTER TABLE `" + tableName + "` ADD CONSTRAINT `" + constraintName
                    + "` FOREIGN KEY (`" + columnName + "`) REFERENCES `customer`(`customerid`)"
                    + " ON UPDATE " + updateRule + " ON DELETE " + deleteRule);
        }
    }

    private String normalizeRule(Object rule) {
        return rule == null ? "RESTRICT" : String.valueOf(rule);
    }
}
