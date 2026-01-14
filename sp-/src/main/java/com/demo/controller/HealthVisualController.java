package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/health-visual")
@CrossOrigin
public class HealthVisualController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /** 体温 */
    @GetMapping("/temperature/{residentId}")
    public Map<String, Object> temperature(@PathVariable Integer residentId) {
        String sql = "SELECT measure_time, temperature FROM health_body_temperature WHERE resident_id=? ORDER BY measure_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 血压 */
    @GetMapping("/blood-pressure/{residentId}")
    public Map<String, Object> bloodPressure(@PathVariable Integer residentId) {
        String sql = "SELECT measure_time, systolic, diastolic FROM health_blood_pressure WHERE resident_id=? ORDER BY measure_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 血氧 */
    @GetMapping("/blood-oxygen/{residentId}")
    public Map<String, Object> bloodOxygen(@PathVariable Integer residentId) {
        String sql = "SELECT measure_time, oxygen_saturation FROM health_blood_oxygen WHERE resident_id=? ORDER BY measure_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 血糖 */
    @GetMapping("/blood-sugar/{residentId}")
    public Map<String, Object> bloodSugar(@PathVariable Integer residentId) {
        String sql = "SELECT measure_time, level FROM health_blood_sugar WHERE resident_id=? ORDER BY measure_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 心率 */
    @GetMapping("/heart-rate/{residentId}")
    public Map<String, Object> heartRate(@PathVariable Integer residentId) {
        String sql = "SELECT measure_time, rate FROM health_heart_rate WHERE resident_id=? ORDER BY measure_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 睡眠质量 */
    @GetMapping("/sleep/{residentId}")
    public Map<String, Object> sleep(@PathVariable Integer residentId) {
        String sql = "SELECT create_time as measure_time, sleep_duration, sleep_quality FROM health_sleep_quality WHERE resident_id=? ORDER BY create_time";
        return ok(jdbcTemplate.queryForList(sql, residentId));
    }

    /** 统一返回格式 */
    private Map<String, Object> ok(List<Map<String, Object>> data) {
        Map<String, Object> map = new HashMap<>();
        map.put("success", true);
        map.put("data", data);
        return map;
    }
}