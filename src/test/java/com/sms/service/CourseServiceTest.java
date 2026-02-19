package com.sms.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sms.model.Course;
import com.sms.model.Department;
import com.sms.model.User;
import com.sms.repository.CourseRepository;
import com.sms.repository.DepartmentRepository;
import com.sms.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CourseService courseService;

    private Course course;
    private Department department;
    private User teacher;

    @BeforeEach
    void setUp() {
        department = new Department("CSE");
        department.setId(1L);

        teacher = new User();
        teacher.setId(1L);
        teacher.setName("Prof Smith");

        course = new Course();
        course.setId(1L);
        course.setName("Data Structures");
        course.setCode("CSE201");
        course.setDepartment(department);
        course.setTeacher(teacher);
    }

    @Test
    void getAllCourses_shouldReturnAllCourses() {
        when(courseRepository.findAll()).thenReturn(Arrays.asList(course));

        List<Course> courses = courseService.getAllCourses();

        assertEquals(1, courses.size());
        assertEquals("Data Structures", courses.get(0).getName());
    }

    @Test
    void findById_shouldReturnCourse() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        Course result = courseService.findById(1L);

        assertNotNull(result);
        assertEquals("CSE201", result.getCode());
    }

    @Test
    void findById_notFound_shouldReturnNull() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        Course result = courseService.findById(99L);

        assertNull(result);
    }

    @Test
    void saveCourse_shouldSaveCourse() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(userRepository.findById(1L)).thenReturn(Optional.of(teacher));

        courseService.saveCourse("Algorithms", "CSE301", 1L, 1L);

        verify(courseRepository).save(any(Course.class));
    }

    @Test
    void updateCourse_shouldUpdateExistingCourse() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(userRepository.findById(1L)).thenReturn(Optional.of(teacher));

        courseService.updateCourse(1L, "Updated", "CSE999", 1L, 1L);

        verify(courseRepository).save(any(Course.class));
    }

    @Test
    void deleteCourse_shouldCallDeleteById() {
        courseService.deleteCourse(1L);

        verify(courseRepository).deleteById(1L);
    }
}
