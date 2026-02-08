package dao.daoImpl;

import dao.DoctorDao;
import dao.GenericDao;
import dataBase.DataBasa;
import models.Department;
import models.Doctor;
import models.Hospital;

import java.util.List;

public class DoctorDaoImpl implements GenericDao<Doctor>, DoctorDao {
    @Override
    public Doctor findDoctorById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            for (Doctor d : h.getDoctors()) {
                if (d.getId().equals(id)) {
                    return d;
                }
            }
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorId) {
        Department departmentFound = null;
        for (Hospital h : DataBasa.hospitals){
        for (Department d : h.getDepartments()) {
            if (d.getId().equals(departmentId)) {
                departmentFound = d;
                break;
            }
            for(Long doctorId1 : doctorId){
                Doctor doctor = findDoctorById(doctorId1);
                if(doctor !=null){
                    departmentFound.getDoctors().add(doctor);
                }else {
                    return "Doctor with this id not found!";
                }
            }
            return "Doctor assigned to department";
        }
        }
        if(departmentFound==null) {
            return "Department not found!";
        }
          for(Long dId : doctorId){
              Doctor doctor = findDoctorById(dId);
              departmentFound.getDoctors().add(doctor);
          }
          return "Doctor assigned to the department!";
    }


    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(id)){
                return h.getDoctors();
            }
        }
        return List.of();
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Hospital h : DataBasa.hospitals){
        for (Department d : h.getDepartments()) {
            if (d.getId().equals(id)) {
                return d.getDoctors();
            }
        }
        }
        return List.of();
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(hospitalId)){
                h.getDoctors().add(doctor);
                return "Doctor added!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            List<Doctor> doctors = h.getDoctors();
            for (int i = 0; i < doctors.size(); i++) {
                if(doctors.get(i).getId().equals(id)){
                    doctors.remove(i);
                    break;
                }
            }
            for (Department d : h.getDepartments()){
                List<Doctor> doctorsFromDep = d.getDoctors();
                for (int i = 0; i < doctorsFromDep.size(); i++) {
                    if(doctorsFromDep.get(i).getId().equals(id)){
                        doctorsFromDep.remove(i);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Doctor doctor) {
        Doctor oldDoctor = findDoctorById(id);
        oldDoctor.setFullName(doctor.getFullName());
        oldDoctor.setLastName(doctor.getLastName());
        oldDoctor.setGender(doctor.getGender());
        oldDoctor.setExperienceYear(doctor.getExperienceYear());
        return "Doctor updated!";
    }
}
