package com.webServices.webservicesbasic.service;




import com.webServices.webservicesbasic.entities.Student;
import com.webServices.webservicesbasic.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    @PersistenceContext
    EntityManager entityManager;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Page<Student> findAllStudents(Student student, Pageable page) {
        return studentRepository.findAllStudents(student.getFirstName(), page);
    }

    public Student findStudentById(Long studentId)
    {
        return  studentRepository.findStudentById(studentId);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }


//    public Page<EmergencyLevel> findAllEmergencyLevel(Pageable pagable) {
//        Page<EmergencyLevel> emergencyLevelList = emergencyLevelRepository.findAll(pagable);
//        return emergencyLevelList;
//    }
//
//    public EmergencyLevel saveEmergencyLevel(EmergencyLevel emergencyLevel) {
//        return emergencyLevelRepository.save(emergencyLevel);
//    }
//
//    public void deleteEmergencyLevel(EmergencyLevel emergencyLevel) {
//        emergencyLevelRepository.delete(emergencyLevel);
//    }
//    public void deleteEmergencyLevel(Long id) {
//        emergencyLevelRepository.deleteById(id);
//    }
//
//    public EmergencyLevel findEmergencyLevelById(Long emergencyLevelId)
//    {
//        return emergencyLevelRepository.findEmergencyLevelById(emergencyLevelId);
//    }
//
//
//    public Page<EmergencyLevel> searchEmergencyLevel(EmergencyLevelDTO emergencyLevelDTO, Pageable page)
//    {
//        if(emergencyLevelDTO.getNameAr() != null)
//            emergencyLevelDTO.setNameAr(emergencyLevelDTO.getNameAr().trim().toLowerCase());
//        return emergencyLevelRepository.searchEmergencyLevel(emergencyLevelDTO.getNameAr(), emergencyLevelDTO.getPercent(), page);
//    }
//
//    public EmergencyLevel checkIfEmergencyLevelFound(EmergencyLevelDTO emergencyLevelDTO)
//    {
//
//        if(emergencyLevelDTO.getNameAr() != null)
//            emergencyLevelDTO.setNameAr(emergencyLevelDTO.getNameAr().trim().toLowerCase());
//        return emergencyLevelRepository.checkIfEmergencyLevelFound(emergencyLevelDTO.getNameAr(), emergencyLevelDTO.getEmergencyLevelId());
//    }



}
