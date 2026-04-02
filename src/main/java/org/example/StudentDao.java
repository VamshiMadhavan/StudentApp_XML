package org.example;


import org.springframework.jdbc.core.JdbcTemplate;

public class StudentDao {
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void insertStudent(String name, String address, int math, int science, int english, int hindi) {
        int total = math + science + english + hindi;
        double percentage = total / 4.0;

        String sql = "INSERT INTO Student (name, address, math, science, english, hindi, total, percentage) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, name, address, math, science, english, hindi, total, percentage);
    }
}

