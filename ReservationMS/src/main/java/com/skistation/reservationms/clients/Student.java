package com.skistation.reservationms.clients;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Student {
    Long studentId;
    String nomStudent;
    String prenomStudent;
    String nicStudent;
    Date dateOfBirth;

}