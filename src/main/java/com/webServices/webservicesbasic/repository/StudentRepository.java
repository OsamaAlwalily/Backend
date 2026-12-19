package com.webServices.webservicesbasic.repository;



import com.webServices.webservicesbasic.entities.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {



    @Query("Select s from Student s where (lower(s.firstName) like concat(concat('%',?1),'%') or ?1 is null)")
    public Page<Student> findAllStudents(String firstName, Pageable page);


        @Query("Select s from Student s where s.studentId = ?1")
    public Student findStudentById(Long studentId);

//    @Query("Select em from EmergencyLevel em where em.emergencyLevelId = ?1")
//    public EmergencyLevel findEmergencyLevelById(Long emergencyLevelId);
//    @Query("Select em from EmergencyLevel em where (lower(em.nameAr) like concat(concat('%',?1),'%') or ?1 is null) and (em.percent = ?2 or ?2 is null) " +
//            " and (em.active = true) order by em.emergencyLevelId")
//    public Page<EmergencyLevel> searchEmergencyLevel(String nameAr, Long percent, Pageable page);
//
//    @Query("Select em from EmergencyLevel em where (em.emergencyLevelId <> ?2 or ?2 is null) and (lower(TRIM(em.nameAr)) = ?1) " +
//            " and (em.active = true)")
//    public EmergencyLevel checkIfEmergencyLevelFound(String nameAr, Long exceptedId);

    }
