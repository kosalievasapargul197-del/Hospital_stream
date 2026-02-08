package servce.serviceImpl;

import dao.HospitalDao;
import dao.daoImpl.HospitalDaoImpl;
import models.Hospital;
import models.Patient;
import servce.HospitalService;


import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {
    HospitalDao hospitalDao = new HospitalDaoImpl();
    @Override
    public String addHospital(Hospital hospital) {
        hospitalDao.addHospital(hospital);
        return "Hospital added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        Hospital hospital = hospitalDao.findHospitalById(id);
        if(hospital == null){
            throw new RuntimeException("Hospital with id "+id+" not found!");
        }
        return hospital;
    }

    @Override
    public List<Hospital> getAllHospital() {
        List<Hospital> hospitals = hospitalDao.getAllHospital();
        if(hospitals.isEmpty()){
            throw new RuntimeException("Hospital is empty");
        }
        return hospitals;
    }

    @Override
    public List<Patient> getAllPatientsFromHospital(Long id) {
        Hospital hospital = (Hospital) hospitalDao.getAllPatientsFromHospital(id);
        if(hospital == null){
            throw new RuntimeException("Hospital with this id not found!");
        }

        return hospitalDao.getAllPatientsFromHospital(id);
    }

    @Override
    public String deleteHospitalById(Long id) {
        String s = hospitalDao.deleteHospitalById(id);
        if(s.toLowerCase().contains("not found!")){
            throw new RuntimeException("Hospital with this id not found!");
        }
        return s;
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String,Hospital> hospitalMap = hospitalDao.getAllHospitalByAddress(address);
            if(hospitalMap.isEmpty()){
                throw new RuntimeException("Hospital with this address not found!");
            }

        return hospitalMap;
    }
}
