package com.skistation.reservationms.clients.service;

import com.skistation.reservationms.clients.Student;
import com.skistation.reservationms.dto.StudentDTO;
import com.skistation.reservationms.entities.Reservation;
import com.skistation.reservationms.repository.IReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ReservationService implements IReservationService {
    private final IReservationRepository reservationRepository;

    public ReservationService(IReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation addReservation(StudentDTO student) {
        Reservation res = new Reservation();
        if (student == null) {
            throw new IllegalArgumentException("Student does not exist.");
        }
        res.setStudentId(student.getStudentId());
        res.setStartDate(LocalDate.now());
        res.setEndDate(LocalDate.now().plusYears(1));
       // res.isValid(true);
        return reservationRepository.save(res);
    }

}
