package com.codegnan.mapper;

import com.codegnan.dto.DoctorDto;
import com.codegnan.entity.Doctor;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-06T17:26:40+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 25.0.1 (Eclipse Adoptium)"
)
@Component
public class DoctorMapperImpl implements DoctorMapper {

    @Override
    public DoctorDto toDto(Doctor doctor) {
        if ( doctor == null ) {
            return null;
        }

        Integer doctorId = null;
        String fieldSpeciality = null;
        Integer yrsExperience = null;
        String qualifications = null;
        Double monthlyPay = null;
        List<Integer> encounterIds = null;

        doctorId = doctor.getId();
        fieldSpeciality = doctor.getSpecialization();
        yrsExperience = doctor.getExperience();
        qualifications = doctor.getDegrees();
        monthlyPay = doctor.getSalary();
        encounterIds = mapVisitIds( doctor.getVisits() );

        DoctorDto doctorDto = new DoctorDto( doctorId, fieldSpeciality, yrsExperience, qualifications, monthlyPay, encounterIds );

        doctorDto.setEmailAddress( doctor.getEmail() );
        doctorDto.setPhone( doctor.getMobile() );
        doctorDto.setName( doctor.getName() );
        doctorDto.setGender( doctor.getGender() );

        return doctorDto;
    }

    @Override
    public Doctor toEntity(DoctorDto dto) {
        if ( dto == null ) {
            return null;
        }

        Doctor doctor = new Doctor();

        doctor.setId( dto.getDoctorId() );
        doctor.setEmail( dto.getEmailAddress() );
        doctor.setMobile( dto.getPhone() );
        doctor.setSpecialization( dto.getFieldSpeciality() );
        doctor.setExperience( dto.getYrsExperience() );
        doctor.setDegrees( dto.getQualifications() );
        doctor.setSalary( dto.getMonthlyPay() );
        doctor.setGender( dto.getGender() );
        doctor.setName( dto.getName() );

        return doctor;
    }
}
