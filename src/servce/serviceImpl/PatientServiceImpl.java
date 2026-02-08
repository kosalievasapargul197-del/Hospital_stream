package servce.serviceImpl;

import dao.PatientDao;
import dao.daoImpl.PatientDaoImpl;
import models.Patient;
import servce.PatientService;

import java.util.List;
import java.util.Map;

public class PatientServiceImpl implements PatientService {
    PatientDao patientDao = new PatientDaoImpl();
    @Override
    public String addPatientToHospital(Long id, List<Patient> patients) {
      String s = patientDao.addPatientToHospital(id,patients);
      if(s.toLowerCase().contains("Not found!")){
          throw new RuntimeException(s);
      }
      return s;
    }

    @Override
    public Patient getPatientById(Long id) {
     Patient patient = patientDao.getPatientById(id);
     if(patient==null){
         throw new RuntimeException("Patient with id "+id+" not found!");
     }
     return patient;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer,Patient> map=patientDao.getPatientByAge();
        if(map.isEmpty()){
            throw new RuntimeException("Patients not found!");
        }
        return map;
    }

    @Override
    public List<Patient> sortPatientByAge(String ascOrDesc) {
        List<Patient> patients = patientDao.sortPatientByAge(ascOrDesc);
        if(patients.isEmpty()){
            throw new RuntimeException("Patients not found!");
        }
        return patients;
    }

    @Override
    public String add(Long hospitalId, Patient patient) {
      String s = patientDao.add(hospitalId,patient);
      if(s.toLowerCase().contains("Not found!")){
          throw new RuntimeException(s);
      }
      return s;
    }

    @Override
    public void removeById(Long id) {
        Patient patient = patientDao.getPatientById(id);
        if(patient==null){
            throw new RuntimeException("Patient with id "+id+" not found!");
        }
        patientDao.removeById(id);
    }

    @Override
    public String updateById(Long id, Patient patient) {
        String s = patientDao.updateById(id,patient);
        if(s.toLowerCase().contains("Not found!")){
            throw new RuntimeException(s);
        }
        return s;
    }
}
