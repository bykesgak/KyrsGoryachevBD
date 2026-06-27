package dao;

import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkloadDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();


    public void addWorkload(Workload workload) throws SQLException {

        String sql = """
                INSERT INTO workloads
                (teacher_id, group_id, subject_id, lesson_type_id, hours_count)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, workload.getTeacher().getTeacherId());
            ps.setInt(2, workload.getGroup().getGroupId());
            ps.setInt(3, workload.getSubject().getSubjectId());
            ps.setInt(4, workload.getLessonType().getLessonTypeId());
            ps.setInt(5, workload.getHoursCount());

            ps.executeUpdate();
        }
    }


    public List<Workload> getAllWorkloads() throws SQLException {

        List<Workload> workloads = new ArrayList<>();

        String sql = """
                SELECT
                    w.*,

                    t.teacher_id,
                    t.last_name,
                    t.first_name,
                    t.middle_name,
                    t.phone,
                    t.experience,

                    g.group_id,
                    g.name AS group_name,
                    g.students_count,
                    g.direction_id,
                    g.specialty_id,

                    s.subject_id,
                    s.name AS subject_name,

                    lt.lesson_type_id,
                    lt.name AS lesson_type_name

                FROM workloads w

                JOIN teachers t
                    ON w.teacher_id = t.teacher_id

                JOIN student_groups g
                    ON w.group_id = g.group_id

                JOIN subjects s
                    ON w.subject_id = s.subject_id

                JOIN lesson_types lt
                    ON w.lesson_type_id = lt.lesson_type_id
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Teacher teacher = new Teacher(
                        rs.getInt("teacher_id"),
                        rs.getString("last_name"),
                        rs.getString("first_name"),
                        rs.getString("middle_name"),
                        rs.getString("phone"),
                        rs.getInt("experience")
                );

                Group group = new Group();
                group.setGroupId(rs.getInt("group_id"));
                group.setName(rs.getString("group_name"));
                group.setStudentsCount(rs.getInt("students_count"));

                // если у тебя есть поля в модели — добавь:


                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name")
                );

                LessonType lessonType = new LessonType(
                        rs.getInt("lesson_type_id"),
                        rs.getString("lesson_type_name")
                );

                Workload workload = new Workload(
                        rs.getInt("workload_id"),
                        teacher,
                        group,
                        subject,
                        lessonType,
                        rs.getInt("hours_count")
                );

                workloads.add(workload);
            }
        }

        return workloads;
    }


    public void updateWorkload(Workload workload) throws SQLException {

        String sql = """
                UPDATE workloads
                SET teacher_id=?,
                    group_id=?,
                    subject_id=?,
                    lesson_type_id=?,
                    hours_count=?
                WHERE workload_id=?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, workload.getTeacher().getTeacherId());
            ps.setInt(2, workload.getGroup().getGroupId());
            ps.setInt(3, workload.getSubject().getSubjectId());
            ps.setInt(4, workload.getLessonType().getLessonTypeId());
            ps.setInt(5, workload.getHoursCount());
            ps.setInt(6, workload.getWorkloadId());

            ps.executeUpdate();
        }
    }


    public void deleteWorkload(int id) throws SQLException {

        String sql = "DELETE FROM workloads WHERE workload_id=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}