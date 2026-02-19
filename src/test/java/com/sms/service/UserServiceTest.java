package com.sms.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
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
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sms.model.Department;
import com.sms.model.Role;
import com.sms.model.User;
import com.sms.repository.DepartmentRepository;
import com.sms.repository.UserRepository;


@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User student;
    private User teacher;
    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department("CSE");
        department.setId(1L);

        student = new User();
        student.setId(1L);
        student.setName("John");
        student.setEmail("john@test.com");
        student.setPassword("encoded");
        student.setRole(Role.STUDENT);
        student.setDepartment(department);

        teacher = new User();
        teacher.setId(2L);
        teacher.setName("Prof Smith");
        teacher.setEmail("smith@test.com");
        teacher.setPassword("encoded");
        teacher.setRole(Role.TEACHER);
        teacher.setDepartment(department);
    }

    @Test
    void registerUser_shouldSaveUser() {
        when(passwordEncoder.encode("password")).thenReturn("encoded");
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        userService.registerUser("John", "john@test.com", "password", Role.STUDENT, 1L);

        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerUser_withNullDepartment_shouldSaveUser() {
        when(passwordEncoder.encode("password")).thenReturn("encoded");

        userService.registerUser("John", "john@test.com", "password", Role.STUDENT, null);

        verify(userRepository).save(any(User.class));
        verify(departmentRepository, never()).findById(anyLong());
    }

    @Test
    void findByEmail_shouldReturnUser() {
        when(userRepository.findByEmail("john@test.com")).thenReturn(Optional.of(student));

        User result = userService.findByEmail("john@test.com");

        assertNotNull(result);
        assertEquals("John", result.getName());
    }

    @Test
    void findByEmail_notFound_shouldReturnNull() {
        when(userRepository.findByEmail("missing@test.com")).thenReturn(Optional.empty());

        User result = userService.findByEmail("missing@test.com");

        assertNull(result);
    }

    @Test
    void findById_shouldReturnUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(student));

        User result = userService.findById(1L);

        assertNotNull(result);
        assertEquals("John", result.getName());
    }

    @Test
    void getAllStudents_shouldReturnOnlyStudents() {
        when(userRepository.findByRole(Role.STUDENT)).thenReturn(Arrays.asList(student));

        List<User> students = userService.getAllStudents();

        assertEquals(1, students.size());
        assertEquals(Role.STUDENT, students.get(0).getRole());
    }

    @Test
    void getAllTeachers_shouldReturnOnlyTeachers() {
        when(userRepository.findByRole(Role.TEACHER)).thenReturn(Arrays.asList(teacher));

        List<User> teachers = userService.getAllTeachers();

        assertEquals(1, teachers.size());
        assertEquals(Role.TEACHER, teachers.get(0).getRole());
    }

    @Test
    void updateProfile_shouldUpdateNameAndDepartment() {
        when(userRepository.findByEmail("john@test.com")).thenReturn(Optional.of(student));
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        userService.updateProfile("john@test.com", "John Updated", 1L);

        verify(userRepository).save(any(User.class));
    }

    @Test
    void updateUser_shouldUpdateFields() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(student));
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        userService.updateUser(1L, "Updated", "updated@test.com", 1L);

        verify(userRepository).save(any(User.class));
    }

    @Test
    void deleteUser_shouldCallDeleteById() {
        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }
}
