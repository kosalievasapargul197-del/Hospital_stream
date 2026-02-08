package servce.serviceImpl;

import dao.DepartmentDao;
import dao.DoctorDao;
import dao.daoImpl.DoctorDaoImpl;
import models.Doctor;
import servce.DoctorService;

import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    DoctorDao doctorDao = new DoctorDaoImpl();
    @Override
    public Doctor findDoctorById(Long id) {
        Doctor doctor = doctorDao.findDoctorById(id);
        if(doctor==null){
            throw new RuntimeException("Doctor with id "+id+" not found!");
        }
        return doctor;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorId) {
     String s = doctorDao.assignDoctorToDepartment(departmentId,doctorId);
     if(s.toLowerCase().contains("not found!")){
         throw new RuntimeException(s);
     }
     return s;
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        List<Doctor> doctors = doctorDao.getAllDoctorsByHospitalId(id);
        if(doctors.isEmpty()){
            throw new RuntimeException("Doctors not found!");
        }
        return doctors;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        List<Doctor> doctors  = doctorDao.getAllDoctorsByDepartmentId(id);
        if(doctors.isEmpty()){
            throw new RuntimeException("Doctors not found!");
        }
        return doctors;
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
    String s = doctorDao.add(hospitalId,doctor);
    if(s.toLowerCase().contains("Not found!")){
        throw new RuntimeException(s);
    }
    return s;
    }

    @Override
    public void removeById(Long id) {
        Doctor doctor = doctorDao.findDoctorById(id);
        if(doctor==null){
            throw new RuntimeException("Doctor with id "+id+" not found!");
        }
        doctorDao.removeById(id);

    }

    @Override
    public String updateById(Long id, Doctor doctor) {
       String s = doctorDao.updateById(id,doctor);
       if(s.toLowerCase().contains("not found!")){
           throw new RuntimeException(s);
       }
       return s;
    }
}
