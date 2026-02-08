package servce;

import models.Patient;

import java.util.List;
import java.util.Map;

public interface PatientService extends GenericService<Patient> {
    String addPatientToHospital(Long id, List<Patient> patients);
    Patient getPatientById(Long id);
    Map<Integer,Patient> getPatientByAge();
    List<Patient> sortPatientByAge(String ascOrDesc);
}
