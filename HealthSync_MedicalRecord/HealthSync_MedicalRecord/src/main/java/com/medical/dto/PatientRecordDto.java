package com.medical.dto;

import java.util.ArrayList;
import java.util.List;



import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRecordDto {
	
	private Long id;
	private String firstName;
	private String lastName;
	private String dob;
	private com.medical.entity.Gender geneder;
	private long contactNumber;
	private String email;
	private String address;
//	private InsurancePlan insurance;
//	private InsuranceStatus status;
	private List<MedicalRecordPatientDto> medicalRecords = new ArrayList<>();
}
