package com.eventportal.eventregistrationportal.controller;

import com.eventportal.eventregistrationportal.entity.Participant;
import com.eventportal.eventregistrationportal.entity.Student;
import com.eventportal.eventregistrationportal.repository.ParticipantRepository;
import com.eventportal.eventregistrationportal.repository.StudentRepository;
import com.eventportal.eventregistrationportal.service.EmailService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Controller
@RequestMapping("/student")
public class StudentController {


    private final StudentRepository studentRepository;
    private final ParticipantRepository participantRepository;
    private final EmailService emailService;

    private final Map<String, String> otpStorage =
            new HashMap<>();

    private final Map<String, Student> pendingStudents =
            new HashMap<>();

    public StudentController(
            StudentRepository studentRepository,
            ParticipantRepository participantRepository,
            EmailService emailService) {

        this.studentRepository = studentRepository;
        this.participantRepository = participantRepository;
        this.emailService = emailService;
    }

    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("student",
                new Student());

        return "student-register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @ModelAttribute Student student,
            Model model) {

        Optional<Student> existingStudent =
                studentRepository.findByEmail(
                        student.getEmail());

        if (existingStudent.isPresent()) {

            model.addAttribute("student",
                    new Student());

            model.addAttribute("error",
                    "Email already registered. Please login.");

            return "student-register";
        }

        String otp =
                String.valueOf(
                        100000 + new Random().nextInt(900000));

        otpStorage.put(
                student.getEmail(),
                otp);

        pendingStudents.put(
                student.getEmail(),
                student);

        emailService.sendOtpEmail(
                student.getEmail(),
                otp);

        model.addAttribute(
                "email",
                student.getEmail());

        return "otp-verification";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestParam String email,
            @RequestParam String otp) {

        String storedOtp =
                otpStorage.get(email);

        if (storedOtp != null &&
                storedOtp.equals(otp)) {

            Student student =
                    pendingStudents.get(email);

            studentRepository.save(student);

            otpStorage.remove(email);
            pendingStudents.remove(email);

            return "redirect:/student/login";
        }

        return "redirect:/student/register";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "student-login";
    }

    @PostMapping("/login")
    public String loginStudent(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        Optional<Student> student =
                studentRepository.findByEmail(email);

        if (student.isPresent()
                && student.get()
                .getPassword()
                .equals(password)) {

            session.setAttribute(
                    "loggedInStudent",
                    student.get());

            return "redirect:/student/dashboard";
        }

        return "redirect:/student/login";
    }

    @GetMapping("/dashboard")
    public String studentDashboard(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent");

        if(student == null) {
            return "redirect:/student/login";
        }

        model.addAttribute(
                "studentName",
                student.getStudentName());

        return "student-dashboard";
    }

    @GetMapping("/my-registrations")
    public String myRegistrations(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent");

        if(student == null) {
            return "redirect:/student/login";
        }

        List<Participant> registrations =
                participantRepository
                        .findByStudentStudentId(
                                student.getStudentId());

        model.addAttribute(
                "registrations",
                registrations);

        model.addAttribute(
                "studentName",
                student.getStudentName());

        return "my-registrations";
    }

    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        session.invalidate();

        return "redirect:/student/login";
    }


}
