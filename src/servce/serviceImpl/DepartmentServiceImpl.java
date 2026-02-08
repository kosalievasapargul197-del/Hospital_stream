package servce.serviceImpl;

import dao.DepartmentDao;
import dao.daoImpl.DepartmentDaoImpl;
import models.Department;
import servce.DepartmentService;
import servce.GenericService;

import java.util.List;

public class DepartmentServiceImpl implements GenericService<Department>,DepartmentService {
    DepartmentDao departmentDao = new DepartmentDaoImpl();

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        List<Department> departments = departmentDao.getAllDepartmentByHospital(id);
        if(departments.isEmpty()){
            throw new RuntimeException("Department is empty!");
        }
        return departments;
    }

    @Override
    public Department findDepartmentByName(String name) {
        Department d = departmentDao.findDepartmentByName(name);
        if(d == null){
            throw new RuntimeException("Department with this name not found!");

        }
        return d;
    }

    @Override
    public String add(Long hospitalId, Department department) {
        departmentDao.add(hospitalId,department);
        return "";
    }

    @Override
    public void removeById(Long id) {
        departmentDao.removeById(id);
    }

    @Override
    public String updateById(Long id, Department department) {
        departmentDao.updateById(id,department);
        return "";
    }
}
