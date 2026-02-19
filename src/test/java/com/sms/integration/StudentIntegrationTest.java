package com.sms.integration;

import com.sms.model.Department;
import com.sms.model.Role;
import com.sms.model.User;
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

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        departmentRepository.deleteAll();

        Department dept = new Department("CSE");
        departmentRepository.save(dept);

        User student = new User();
        student.setName("Student One");
        student.setEmail("student@test.com");
        student.setPassword(passwordEncoder.encode("password"));
        student.setRole(Role.STUDENT);
        student.setDepartment(dept);
        userRepository.save(student);
    }

    @Test
    void studentHome_withStudentRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/student/home")
                .with(user("student@test.com").roles("STUDENT")))
                .andExpect(status().isOk())
                .andExpect(view().name("student/home"));
    }

    @Test
    void studentCourses_withStudentRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/student/courses")
                .with(user("student@test.com").roles("STUDENT")))
                .andExpect(status().isOk())
                .andExpect(view().name("student/courses"));
    }

    @Test
    void studentDepartments_withStudentRole_shouldSucceed() throws Exception {
        mockMvc.perform(get("/student/departments")
                .with(user("student@test.com").roles("STUDENT")))
                .andExpect(status().isOk())
                .andExpect(view().name("student/departments"));
    }

    @Test
    void studentHome_withTeacherRole_shouldBeForbidden() throws Exception {
        mockMvc.perform(get("/student/home")
                .with(user("teacher@test.com").roles("TEACHER")))
                .andExpect(status().isForbidden());
    }
}
