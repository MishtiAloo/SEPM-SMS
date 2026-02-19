package com.sms.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sms.model.User;
import com.sms.service.CourseService;
import com.sms.service.DepartmentService;
import com.sms.service.UserService;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private DepartmentService departmentService;

    // ---- Home ----
    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        model.addAttribute("studentCount", userService.getAllStudents().size());
        model.addAttribute("courseCount", courseService.getAllCourses().size());
        model.addAttribute("departmentCount", departmentService.getAllDepartments().size());
        return "teacher/home";
    }

    // ---- Students (Edit allowed) ----
    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", userService.getAllStudents());
        return "teacher/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", userService.findById(id));
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "teacher/student-edit";
    }

    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam Long departmentId) {
        userService.updateUser(id, name, email, departmentId);
        return "redirect:/teacher/students";
    }

    @PostMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/teacher/students";
    }

    // ---- Courses (Edit allowed) ----
    @GetMapping("/courses")
    public String courses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "teacher/courses";
    }

    @GetMapping("/courses/add")
    public String addCourseForm(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("teachers", userService.getAllTeachers());
        return "teacher/course-form";
    }

    @PostMapping("/courses/add")
    public String addCourse(@RequestParam String name,
            @RequestParam String code,
            @RequestParam Long departmentId,
            @RequestParam Long teacherId) {
        courseService.saveCourse(name, code, departmentId, teacherId);
        return "redirect:/teacher/courses";
    }

    @GetMapping("/courses/edit/{id}")
    public String editCourseForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("teachers", userService.getAllTeachers());
        return "teacher/course-form";
    }

    @PostMapping("/courses/edit/{id}")
    public String updateCourse(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam String code,
            @RequestParam Long departmentId,
            @RequestParam Long teacherId) {
        courseService.updateCourse(id, name, code, departmentId, teacherId);
        return "redirect:/teacher/courses";
    }

    @PostMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/teacher/courses";
    }

    // ---- Departments (View only) ----
    @GetMapping("/departments")
    public String departments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "teacher/departments";
    }

    // ---- Teachers (View only) ----
    @GetMapping("/teachers")
    public String teachers(Model model) {
        model.addAttribute("teachers", userService.getAllTeachers());
        return "teacher/teachers";
    }

    // ---- Profile (Edit allowed) ----
    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "teacher/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(Principal principal,
            @RequestParam String name,
            @RequestParam Long departmentId) {
        userService.updateProfile(principal.getName(), name, departmentId);
        return "redirect:/teacher/profile?updated";
    }
}
