import dataBase.GenereteID;
import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import servce.DepartmentService;
import servce.DoctorService;
import servce.HospitalService;
import servce.PatientService;
import servce.serviceImpl.DepartmentServiceImpl;
import servce.serviceImpl.DoctorServiceImpl;
import servce.serviceImpl.HospitalServiceImpl;
import servce.serviceImpl.PatientServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        PatientService patientService = new PatientServiceImpl();
        Scanner scanner = new Scanner(System.in);

        boolean exit = false;
        while (!exit){
            System.out.println("""
                    1.Hospital menu
                    2.Department menu
                    3.Doctor menu
                    4.Patient menu
                    5.Exit
                    """);
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1->{
                    boolean back = false;
                    while (!back){
                        System.out.println("""
                                1.Add hospital
                                2.Find hospital by id
                                3.Get all hospital
                                4.Get all Patients from hospital
                                5.Delete hospital
                                6.Back
                                """);
                        int choice1 = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice1){
                            case 1->{
                                System.out.print("Enter hospital name: ");
                                String name = scanner.nextLine();

                                System.out.println("Enter hospital address: ");
                                String address = scanner.nextLine();

                                Hospital hospital = new Hospital();
                                hospital.setId(GenereteID.getHospitalId());
                                hospital.setHospitalName(name);
                                hospital.setAddress(address);
                                hospitalService.addHospital(hospital);
                                System.out.println("Hospital added!");
                            }
                            case 2->{
                                System.out.print("Enter hospital id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.println(hospitalService.findHospitalById(id));
                            }
                            case 3-> System.out.println(hospitalService.getAllHospital());
                            case 4->{
                                System.out.print("Enter hospital id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.println(hospitalService.getAllPatientsFromHospital(id));
                            }
                            case 5->{
                                System.out.print("Enter hospital id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                hospitalService.deleteHospitalById(id);
                                System.out.println("Hospital deleted!");
                            }
                            case 6-> back = true;
                        }
                    }
                }
                case 2->{
                    boolean back = false;
                    while (!back){
                        System.out.println("""
                                1.Add department
                                2.Get all departments by hospital
                                3.Find department by name
                                4.Update department
                                5.Delete department
                                6.Back
                                """);
                        int choice2 = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice2){
                            case 1->{
                                System.out.println("Enter hospital id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();

                                Department department = new Department();
                                department.setId(GenereteID.getDepartmentId());

                                System.out.println("Enter department name: ");
                                department.setDepartmentName(scanner.nextLine());
                                department.setDoctors(new ArrayList<>());
                                departmentService.add(id,department);
                                System.out.println("Department added!");
                            }
                            case 2->{
                                System.out.println("Enter hospital id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.println(departmentService.getAllDepartmentByHospital(id));
                            }
                            case 3->{
                                System.out.println("Enter department name: ");
                                String name = scanner.nextLine();
                                System.out.println(departmentService.findDepartmentByName(name));
                            }
                            case 4->{
                                System.out.println("Enter department id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                Department department = new Department();
                                System.out.println("Enter new department name: ");
                                department.setDepartmentName(scanner.nextLine());
                                department.setDoctors(new ArrayList<>());
                                departmentService.updateById(id,department);
                                System.out.println("Department updated!");
                            }
                            case 5->{
                                System.out.println("Enter department id:");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                departmentService.removeById(id);
                                System.out.println("Department deleted!");
                            }
                            case 6->back=true;
                        }
                    }
                }
                case 3->{
                    boolean back = false;
                        while (!back) {
                            System.out.println("""
                                      1.Add doctor
                                      2.Assign doctor to department
                                      3.Find doctor by id
                                      4.Get all doctors by hospital id
                                      5.Get all doctors by department id
                                      6.Update doctor
                                      7.Delete doctor
                                      8.Back
                                      """);
                            int choice3 = scanner.nextInt();
                            scanner.nextLine();
                            switch (choice3) {

                                case 1 -> {
                                    System.out.println("Enter hospital id: ");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    Doctor doctor = new Doctor();
                                    doctor.setId(GenereteID.getDoctorId());

                                    System.out.println("Enter first name:");
                                    doctor.setFullName(scanner.nextLine());

                                    System.out.println("Enter last name:");
                                    doctor.setLastName(scanner.nextLine());

                                    System.out.println("Enter experience year:");
                                    doctor.setExperienceYear(scanner.nextInt());
                                    scanner.nextLine();

                                    System.out.println("Enter gender (male/female):");
                                    doctor.setGender(
                                            Gender.valueOf(scanner.nextLine().toUpperCase())
                                    );

                                    System.out.println(doctorService.add(id, doctor));
                                }

                                case 2 -> {
                                    System.out.println("Enter department id:");
                                    Long idDep = scanner.nextLong();
                                    scanner.nextLine();

                                    System.out.println("Enter doctor id:");
                                    Long idDoc = scanner.nextLong();
                                    scanner.nextLine();

                                    List<Long> doctorsId = new ArrayList<>();
                                    doctorsId.add(idDoc);

                                    System.out.println(
                                            doctorService.assignDoctorToDepartment(idDep, doctorsId)
                                    );
                                }

                                case 3 -> {
                                    System.out.println("Enter doctor id:");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    System.out.println(
                                            doctorService.findDoctorById(id)
                                    );
                                }

                                case 4 -> {
                                    System.out.println("Enter hospital id:");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    System.out.println(
                                            doctorService.getAllDoctorsByHospitalId(id)
                                    );
                                }

                                case 5 -> {
                                    System.out.println("Enter department id:");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    System.out.println(
                                            doctorService.getAllDoctorsByDepartmentId(id)
                                    );
                                }

                                case 6 -> {
                                    System.out.println("Enter doctor id:");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    Doctor doctor = new Doctor();

                                    System.out.print("Enter new first name: ");
                                    doctor.setFullName(scanner.nextLine());

                                    System.out.print("Enter new last name: ");
                                    doctor.setLastName(scanner.nextLine());

                                    System.out.print("Enter new experience year: ");
                                    doctor.setExperienceYear(scanner.nextInt());
                                    scanner.nextLine();

                                    System.out.print("Enter new gender (male/female): ");
                                    doctor.setGender(
                                            Gender.valueOf(scanner.nextLine().toUpperCase())
                                    );

                                    System.out.println(
                                            doctorService.updateById(id, doctor)
                                    );
                                }

                                case 7 -> {
                                    System.out.println("Enter doctor id:");
                                    Long id = scanner.nextLong();
                                    scanner.nextLine();

                                    doctorService.removeById(id);
                                    System.out.println("Doctor deleted!");
                                }

                                case 8 -> back = true;
                        }
                    }
                }
                case 4->{
                    boolean back = false;
                    while (!back){
                        System.out.println("""
                                1.Add patient
                                2.Get patient by id
                                3.Get patient by age
                                4.Sort patient by age
                                5.Update patient
                                6.Delete patient
                                7.Back
                                """);
                        int choice4 = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice4){
                            case 1->{
                                System.out.print("Enter hospital id: ");
                                Long hospitalId = scanner.nextLong();
                                scanner.nextLine();
                                Patient patient = new Patient();
                                patient.setId(GenereteID.getPatientId());
                                System.out.print("Enter first name: ");
                                patient.setFirstName(scanner.nextLine());
                                System.out.print("Enter last name: ");
                                patient.setLastName(scanner.nextLine());
                                System.out.print("Enter age: ");
                                patient.setAge(scanner.nextInt());
                                scanner.nextLine();
                                System.out.print("Enter gender (male/female): ");
                                patient.setGender(Gender.valueOf(scanner.nextLine().toUpperCase()));
                                System.out.println(patientService.add(hospitalId, patient));
                            }
                            case 2->{
                                System.out.print("Enter patient id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.println(patientService.getPatientById(id));
                            }
                            case 3->{
                                System.out.println(patientService.getPatientByAge());
                            }
                            case 4->{
                                System.out.print("Enter sort type (asc/desc): ");
                                String sort = scanner.nextLine();
                                System.out.println(patientService.sortPatientByAge(sort));
                            }
                            case 5->{
                                System.out.print("Enter patient id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                Patient patient = new Patient();
                                System.out.print("Enter new first name: ");
                                patient.setFirstName(scanner.nextLine());
                                System.out.print("Enter new last name: ");
                                patient.setLastName(scanner.nextLine());
                                System.out.print("Enter new age: ");
                                patient.setAge(scanner.nextInt());
                                scanner.nextLine();
                                System.out.print("Enter new gender (male/female): ");
                                patient.setGender(Gender.valueOf(scanner.nextLine().toUpperCase()));
                                System.out.println(patientService.updateById(id, patient));
                            }
                            case 6->{
                                System.out.print("Enter patient id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                patientService.removeById(id);
                                System.out.println("Patient deleted!");
                            }
                            case 7->back=true;
                        }
                    }
                }
                case 5->exit=true;
            }
        }
    }
}