package dao.daoImpl;

import dao.DepartmentDao;
import dao.GenericDao;
import dataBase.DataBasa;
import models.Department;
import models.Hospital;

import java.util.Iterator;
import java.util.List;

public class DepartmentDaoImpl implements GenericDao<Department>, DepartmentDao {
    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(id)){
                return h.getDepartments();
            }
        }
        return List.of();
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Hospital h : DataBasa.hospitals){
        for (Department d : h.getDepartments()) {
            if (d.getDepartmentName().equalsIgnoreCase(name)) {
                return d;
            }
        }
        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Department department) {
        for (Hospital h : DataBasa.hospitals){
            if(h.getId().equals(hospitalId)){
                h.getDepartments().add(department);
                return "Department added!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital h : DataBasa.hospitals){
            Iterator<Department> iterator = h.getDepartments().iterator();
            while (iterator.hasNext()) {
                Department d = iterator.next();
                if (d.getId().equals(id)) {
                    iterator.remove();
                    return;
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Department department) {
        for (Hospital h : DataBasa.hospitals){
            for (Department d : h.getDepartments()){
                if(d.getId().equals(id)){
                    d.setDepartmentName(department.getDepartmentName());
                    d.setDoctors(department.getDoctors());
                    return "Department updated!";
                }
            }
        }
        return "Department not found!";
    }
}
