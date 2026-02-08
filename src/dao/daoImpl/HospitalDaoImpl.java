package dao.daoImpl;

import dao.HospitalDao;
import dataBase.DataBasa;
import models.Hospital;
import models.Patient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HospitalDaoImpl implements HospitalDao {

    @Override
    public String addHospital(Hospital hospital) {
        DataBasa.hospitals.add(hospital);
        return "";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(id)){
                return h;
            }
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return DataBasa.hospitals;
    }

    @Override
    public List<Patient> getAllPatientsFromHospital(Long id) {
        Hospital hospital= findHospitalById(id);
        return hospital.getPatients();
    }

    @Override
    public String deleteHospitalById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(id)){
                DataBasa.hospitals.remove(h);
                return "Hospital deleted!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String,Hospital> hospitalMap = new HashMap<>();
        for(Hospital h : DataBasa.hospitals){
            if(h.getAddress().equalsIgnoreCase(address)){
                hospitalMap.put(h.getHospitalName(),h);
            }
        }
        return hospitalMap;
    }
}
