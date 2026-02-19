package com.sms.integration;

import com.sms.model.Department;
import com.sms.model.Role;
import com.sms.model.User;
import com.sms.repository.CourseRepository;
import com.sms.repository.DepartmentRepository;
import com.sms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TeacherIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private Department department;
    private User teacher;

    @BeforeEach
    void setUp() {
        courseRepository.deleteAll();
        userRepository.deleteAll();
        departmentRepository.deleteAll();

        department = new Department("CSE");
        departmentRepository.save(department);

        teacher = new User();
        teacher.setName("Teacher One");
        teacher.setEmail("teacher@test.com");
        teacher.setPassword(passwordEncoder.encode("password"));
        teacher.setRole(Role.TEACHER);
        teacher.setDepartment(department);
        userRepository.save(teacher);
    }

    @Test
    void teacherHome_withTeacherRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/teacher/home")
                .with(user("teacher@test.com").roles("TEACHER")))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/home"));
    }

    @Test
    void teacherStudents_withTeacherRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/teacher/students")
                .with(user("teacher@test.com").roles("TEACHER")))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/students"));
    }

    @Test
    void teacherCourses_withTeacherRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/teacher/courses")
                .with(user("teacher@test.com").roles("TEACHER")))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/courses"));
    }

    @Test
    void addCourse_withTeacherRole_shouldRedirect() throws Exception {
        mockMvc.perform(post("/teacher/courses/add")
                .param("name", "Algorithms")
                .param("code", "CSE301")
                .param("departmentId", department.getId().toString())
                .param("teacherId", teacher.getId().toString())
                .with(user("teacher@test.com").roles("TEACHER"))
                .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teacher/courses"));
    }

    @Test
    void teacherHome_withStudentRole_shouldBeForbidden() throws Exception {
        mockMvc.perform(get("/teacher/home")
                .with(user("student@test.com").roles("STUDENT")))
                .andExpect(status().isForbidden());
    }
}
