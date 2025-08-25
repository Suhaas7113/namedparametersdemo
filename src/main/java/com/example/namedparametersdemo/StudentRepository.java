package com.example.namedparametersdemo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private final RowMapper<Student> rowMapper = new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("subject")
            );
        }
    };

    public int save(Student student) {
        String sql = "INSERT INTO student (name, subject) VALUES (:name, :subject)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", student.getName())
                .addValue("subject", student.getSubject());
        return namedParameterJdbcTemplate.update(sql, params);
    }

    public List<Student> findAll() {
        String sql = "SELECT * FROM student";
        return namedParameterJdbcTemplate.query(sql, rowMapper);
    }

    public Student findById(int id) {
        String sql = "SELECT * FROM student WHERE id = :id";
        return namedParameterJdbcTemplate.queryForObject(sql,Collections.singletonMap("id", id),rowMapper);
    }

    public int update(Student student) {
        String sql = "UPDATE student SET name = :name, subject = :subject WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", student.getId())
                .addValue("name", student.getName())
                .addValue("subject", student.getSubject());
        return namedParameterJdbcTemplate.update(sql, params);
    }

    public int delete(int id) {
        String sql = "DELETE FROM student WHERE id = :id";
        return namedParameterJdbcTemplate.update(sql,Collections.singletonMap("id", id));
    }
}
