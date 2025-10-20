package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.nt.entity.Student;
import com.nt.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
     @Autowired
    private StudentRepository studentRepo;
     @Autowired
    private JavaMailSender mailSender;

   
    @Override
    public Student saveStudent(Student student) {
        calculateResult(student);
        Student saved = studentRepo.save(student);
        sendResultMail(saved);
        return saved;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing = getStudentById(id);

        existing.setName(student.getName());
        existing.setPhoneNo(student.getPhoneNo());
        existing.setBranch(student.getBranch());
        existing.setParent(student.getParent());
        existing.setMaths_A(student.getMaths_A());
        existing.setMaths_B(student.getMaths_B());
        existing.setScience(student.getScience());
        existing.setChemistry(student.getChemistry());
        existing.setEnglish(student.getEnglish());
        existing.setPhysics(student.getPhysics());

        calculateResult(existing);
        Student updated = studentRepo.save(existing);
        sendResultMail(updated);

        return updated;
    }

    public void calculateResult(Student student) {
        int total = student.getMaths_A() + student.getMaths_B() +
                    student.getScience() + student.getChemistry() +
                    student.getEnglish() + student.getPhysics();

        double percentage = total / 6.0;

        boolean anySubjectFail = student.getMaths_A() < 35 || student.getMaths_B() < 35 ||
                                  student.getScience() < 35 || student.getChemistry() < 35 ||
                                  student.getEnglish() < 35 || student.getPhysics() < 35;

        String resultClass;
        if (anySubjectFail) {
            resultClass = "Fail";
        } else if (percentage < 35) resultClass = "Fail";
        else if (percentage < 50) resultClass = "Third Class";
        else if (percentage < 80) resultClass = "Second Class";
        else resultClass = "First Class";

        student.setTotalMarks(total);
        student.setPercentage(percentage);
        student.setResultClass(resultClass);
    }


    public void sendResultMail(Student student) {
        if (student.getParent() != null && student.getParent().getMailId() != null) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(student.getParent().getMailId());
            message.setSubject("Result of " + student.getName());
            message.setText("Hello,\n\nYour child " + student.getName() + " scored "
                    + student.getTotalMarks() + " marks with " + student.getPercentage()
                    + "%.\nResult: " + student.getResultClass() + "\n\nRegards,\nSchool");
            mailSender.send(message);
        }
    }
}
