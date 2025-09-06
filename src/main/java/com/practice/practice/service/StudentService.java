package com.practice.practice.service;

import com.practice.practice.Query.UserQuery;
import com.practice.practice.entity.User;
import com.practice.practice.payload.StudentPayload;
import com.practice.practice.repository.UserRepository;
import com.practice.practice.response.UserResponseDTO;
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
    public List<UserResponseDTO> list(){
        List<UserQuery> users =  studentRepository.findBYAll();
        return users.stream()
                .filter(userQuery -> userQuery.getPhone() != null)
                .map(u -> UserResponseDTO.builder()
                .id(u.getId())
                .name(u.getName())
                .phone(u.getPhone())
                .email(u.getEmail())
                .description(u.getDescription())
                .standard(u.getStandard())
                .build()).toList();
    };
     public UserResponseDTO getById(Long id){
         User user =  studentRepository.findById(id).orElseThrow(()->new RuntimeException("student not find"));
         return UserResponseDTO.builder()
                 .standard(user.getStandard())
                 .description(user.getDescription())
                 .email(user.getEmail())
                 .phone(user.getPhone())
                 .id(user.getId())
                 .name(user.getName())
                 .build();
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
     public String  deleteStudent(Long id){
         if (studentRepository.existsById(id)) {
             studentRepository.deleteById(id);
         }
         return "Delete Student Successfully";


     }
}
