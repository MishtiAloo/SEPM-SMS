package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sms.model.Role;
import com.sms.model.User;
import com.sms.repository.DepartmentRepository;
import com.sms.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerUser(String name, String email, String password, Role role, Long departmentId) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        if (departmentId != null) {
            user.setDepartment(departmentRepository.findById(departmentId).orElse(null));
        }
        userRepository.save(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> getAllStudents() {
        return userRepository.findByRole(Role.STUDENT);
    }

    public List<User> getAllTeachers() {
        return userRepository.findByRole(Role.TEACHER);
    }

    public void updateProfile(String email, String name, Long departmentId) {
        User user = findByEmail(email);
        if (user != null) {
            user.setName(name);
            if (departmentId != null) {
                user.setDepartment(departmentRepository.findById(departmentId).orElse(null));
            }
            userRepository.save(user);
        }
    }

    public void updateUser(Long id, String name, String email, Long departmentId) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setName(name);
            user.setEmail(email);
            if (departmentId != null) {
                user.setDepartment(departmentRepository.findById(departmentId).orElse(null));
            }
            userRepository.save(user);
        }
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
