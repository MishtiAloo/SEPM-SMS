package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.model.Course;
import com.sms.repository.CourseRepository;
import com.sms.repository.DepartmentRepository;
import com.sms.repository.UserRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void saveCourse(String name, String code, Long departmentId, Long teacherId) {
        Course course = new Course();
        course.setName(name);
        course.setCode(code);
        if (departmentId != null) {
            course.setDepartment(departmentRepository.findById(departmentId).orElse(null));
        }
        if (teacherId != null) {
            course.setTeacher(userRepository.findById(teacherId).orElse(null));
        }
        courseRepository.save(course);
    }

    public void updateCourse(Long id, String name, String code, Long departmentId, Long teacherId) {
        Course course = courseRepository.findById(id).orElse(null);
        if (course != null) {
            course.setName(name);
            course.setCode(code);
            if (departmentId != null) {
                course.setDepartment(departmentRepository.findById(departmentId).orElse(null));
            }
            if (teacherId != null) {
                course.setTeacher(userRepository.findById(teacherId).orElse(null));
            }
            courseRepository.save(course);
        }
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
