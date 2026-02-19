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

import com.sms.model.Department;
import com.sms.repository.DepartmentRepository;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department("CSE");
        department.setId(1L);
    }

    @Test
    void getAllDepartments_shouldReturnAll() {
        when(departmentRepository.findAll()).thenReturn(Arrays.asList(department));

        List<Department> departments = departmentService.getAllDepartments();

        assertEquals(1, departments.size());
        assertEquals("CSE", departments.get(0).getName());
    }

    @Test
    void findById_shouldReturnDepartment() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        Department result = departmentService.findById(1L);

        assertNotNull(result);
        assertEquals("CSE", result.getName());
    }

    @Test
    void findById_notFound_shouldReturnNull() {
        when(departmentRepository.findById(99L)).thenReturn(Optional.empty());

        Department result = departmentService.findById(99L);

        assertNull(result);
    }
}
