package com.practice.practice.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

//Data transfer Object
@Getter
@Setter
@Builder
public class UserResponseDTO {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String standard;
    private  String description;
}
