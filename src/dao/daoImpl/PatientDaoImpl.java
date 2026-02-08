package dao.daoImpl;

import dao.GenericDao;
import dao.PatientDao;
import dataBase.DataBasa;
import models.Hospital;
import models.Patient;

import java.util.*;

public class PatientDaoImpl implements GenericDao<Patient>, PatientDao {
    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(hospitalId)){
                h.getPatients().add(patient);
                return "Patient added!";
            }
        }
        return "Patient not found!";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            List<Patient> patients = h.getPatients();
            for (int i = 0; i < patients.size(); i++) {
                if(patients.get(i).getId().equals(id)){
                    patients.remove(i);
                    break;
                }
            }

        }

    }

    @Override
    public String updateById(Long id, Patient patient) {
        for(Hospital h : DataBasa.hospitals){
            for(Patient p : h.getPatients()){
                if(p.getId().equals(id)){
                    p.setFirstName(patient.getFirstName());
                    p.setLastName(patient.getLastName());
                    p.setGender(patient.getGender());
                    p.setAge(patient.getAge());
                    return "Patient added!";
                }
            }
        }
        return "Patient not found!";
    }

    @Override
    public String addPatientToHospital(Long id, List<Patient> patients) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(id)){
                h.getPatients().addAll(patients);
                return "Patient added to the hospital!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public Patient getPatientById(Long id) {
        for(Hospital h : DataBasa.hospitals){
        for (Patient p : h.getPatients()) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer,Patient> patientMap = new HashMap<>();
        for(Hospital h : DataBasa.hospitals){
            for (Patient p : h.getPatients()){
                patientMap.put(p.getAge(),p);
            }
        }
        return patientMap;
    }

    @Override
    public List<Patient> sortPatientByAge(String ascOrDesc) {
        List<Patient> patientList = new ArrayList<>();
        for (Hospital h : DataBasa.hospitals){
            patientList.addAll(h.getPatients());
        }
        Collections.sort(patientList);
        if("desc".equalsIgnoreCase(ascOrDesc)){
            Collections.reverse(patientList);
        }
        return patientList;
    }
}
