package com.codegnan.mapper;

import com.codegnan.dto.VisitDto;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
import java.text.SimpleDateFormat;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-06T17:25:32+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 25.0.1 (Eclipse Adoptium)"
)
@Component
public class VisitMapperImpl implements VisitMapper {

    @Override
    public VisitDto toDto(Visit visit) {
        if ( visit == null ) {
            return null;
        }

        VisitDto visitDto = new VisitDto();

        visitDto.setVisitRef( visit.getId() );
        if ( visit.getDate() != null ) {
            visitDto.setVisitDateStr( new SimpleDateFormat( "dd-MM-yyyy" ).format( visit.getDate() ) );
        }
        visitDto.setDiagnosis( visit.getDisease() );
        visitDto.setWtKg( visit.getWeight() );
        visitDto.setTempC( visit.getTemperature() );
        visitDto.setBpValue( visit.getBp() );
        visitDto.setPaymentType( visit.getModeOfPayment() );
        visitDto.setPid( visitPatientId( visit ) );
        visitDto.setDid( visitDoctorId( visit ) );

        return visitDto;
    }

    @Override
    public Visit toEntity(VisitDto dto) {
        if ( dto == null ) {
            return null;
        }

        Visit visit = new Visit();

        visit.setId( dto.getVisitRef() );
        visit.setDate( dto.getVisitDateStr() );
        visit.setDisease( dto.getDiagnosis() );
        visit.setWeight( dto.getWtKg() );
        visit.setTemperature( dto.getTempC() );
        visit.setBp( dto.getBpValue() );
        visit.setModeOfPayment( dto.getPaymentType() );

        return visit;
    }

    private Integer visitPatientId(Visit visit) {
        if ( visit == null ) {
            return null;
        }
        Patient patient = visit.getPatient();
        if ( patient == null ) {
            return null;
        }
        Integer id = patient.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Integer visitDoctorId(Visit visit) {
        if ( visit == null ) {
            return null;
        }
        Doctor doctor = visit.getDoctor();
        if ( doctor == null ) {
            return null;
        }
        Integer id = doctor.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
