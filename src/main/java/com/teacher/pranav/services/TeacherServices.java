package com.teacher.pranav.services;

import com.teacher.pranav.entity.Teacher;

import java.util.List;

public interface TeacherServices {
    Teacher createTeacher(Teacher teacher);
    List<Teacher> getAllTeachers();
    Teacher getTeacherById(Long id);
    Teacher updateTeacher(Long id, Teacher teacherDetails);
    void deleteTeacher(Long id);
}
