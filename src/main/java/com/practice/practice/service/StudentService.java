package com.practice.practice.service;

import com.practice.practice.Query.UserQuery;
import com.practice.practice.entity.User;
import com.practice.practice.payload.StudentPayload;
import com.practice.practice.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
@AllArgsConstructor
public class StudentService {
//    Autowired -- a class of object created in another class
    private final UserRepository studentRepository;
    public User createStudent(StudentPayload payload){
        User student= new User();
        student.setName(payload.getName());
        student.setEmail(payload.getEmail());
        student.setPhone(payload.getPhone());
        student.setStandard(payload.getStandard());
        student.setDescription(payload.getDescription());
        return studentRepository.save(student);
    }
//    public Student getAllStudents(){
//        return studentRepository.findAll();
//    }
    public List<UserQuery> list(){return studentRepository.findBYAll();};
     public User getById(Long id){
         return studentRepository.findById(id).orElseThrow(()->new RuntimeException("student not find"));
     }
     public User updateStudent(Long id, StudentPayload payload){
         User student= studentRepository.findById(id).orElseThrow(()->new RuntimeException("student not find"));
         student.setName(payload.getName());
         student.setEmail(payload.getEmail());
         student.setPhone(payload.getPhone());
         student.setStandard(payload.getStandard());
         student.setDescription(payload.getDescription());
         return studentRepository.save(student);


     }
     public void  deleteStudent(Long id){
         if (!studentRepository.existsById(id)) {
             throw new RuntimeException("Student not found with id: " + id);
         }
         studentRepository.deleteById(id);
     }
}
