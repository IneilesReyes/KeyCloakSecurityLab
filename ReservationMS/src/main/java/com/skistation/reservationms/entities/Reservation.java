package com.skistation.reservationms.entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;
    @Temporal(TemporalType.DATE)
    LocalDate startDate;
    @Temporal(TemporalType.DATE)
    LocalDate endDate;

    private String yearUniv;

    boolean isValid;

    Long roomId;
    private Long studentId;

}
