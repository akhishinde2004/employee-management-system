package com.akki.ems;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByEmployeeIdAndDate(Long employeeId, LocalDate date);

    @Query(value = """
        SELECT e.name AS name,
               SUM(CASE WHEN a.status = 'PRESENT' THEN 1 ELSE 0 END) AS present,
               SUM(CASE WHEN a.status = 'ABSENT' THEN 1 ELSE 0 END) AS absent
        FROM attendance a
        JOIN employee e ON e.id = a.employee_id
        GROUP BY e.id, e.name
        ORDER BY e.name
        """, nativeQuery = true)
    List<AttendanceReport> report();
}
