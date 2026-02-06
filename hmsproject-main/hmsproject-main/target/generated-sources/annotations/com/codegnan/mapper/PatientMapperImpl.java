package com.codegnan.mapper;

import com.codegnan.dto.PatientDto;
import com.codegnan.entity.Patient;
import java.text.SimpleDateFormat;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-06T17:26:02+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 25.0.1 (Eclipse Adoptium)"
)
@Component
public class PatientMapperImpl implements PatientMapper {

    @Override
    public PatientDto toDto(Patient patient) {
        if ( patient == null ) {
            return null;
        }

        PatientDto patientDto = new PatientDto();

        patientDto.setPatientId( patient.getId() );
        patientDto.setEmailAddress( patient.getEmail() );
        patientDto.setPhone( patient.getMobile() );
        if ( patient.getRegDate() != null ) {
            patientDto.setRegistrationDateStr( new SimpleDateFormat( "dd-MM-yyyy" ).format( patient.getRegDate() ) );
        }
        patientDto.setPatientAge( patient.getAge() );
        patientDto.setEncounterIds( mapVisitIds( patient.getVisits() ) );
        patientDto.setName( patient.getName() );
        patientDto.setGender( patient.getGender() );

        return patientDto;
    }

    @Override
    public Patient toEntity(PatientDto dto) {
        if ( dto == null ) {
            return null;
        }

        Patient patient = new Patient();

        patient.setId( dto.getPatientId() );
        patient.setEmail( dto.getEmailAddress() );
        patient.setMobile( dto.getPhone() );
        patient.setRegDate( dto.getRegistrationDateStr() );
        patient.setAge( dto.getPatientAge() );
        patient.setGender( dto.getGender() );
        patient.setName( dto.getName() );

        return patient;
    }
}
