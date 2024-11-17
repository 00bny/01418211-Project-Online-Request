package ku.cs.models;

import ku.cs.services.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.UUID;

public class UserList {
    private ArrayList<User> users;

    private StudentList studentList;
    private AdvisorList advisorList;
    private FacultyOfficerList facultyOfficerList;
    private DepartmentOfficerList departmentOfficerList;
    private AdminList adminList;

    private StudentListFileDatasource studentListFileDatasource;
    private AdvisorListFileDatasource advisorListFileDatasource;
    private FacultyOfficerListFileDatasource facultyOfficerListFileDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerListFileDatasource;
    private AdminListFileDatasource adminListFileDatasource;

    public UserList() { users = new ArrayList<>(); }

    public ArrayList<User> readUser() {
        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        facultyOfficerListFileDatasource = new FacultyOfficerListFileDatasource("data","role","faculty-officer.csv");
        departmentOfficerListFileDatasource = new DepartmentOfficerListFileDatasource("data","role","department-officer.csv");
        adminListFileDatasource = new AdminListFileDatasource("data","role","admin.csv");

        studentList = studentListFileDatasource.readData();
        advisorList = advisorListFileDatasource.readData();
        facultyOfficerList = facultyOfficerListFileDatasource.readData();
        departmentOfficerList = departmentOfficerListFileDatasource.readData();
        adminList = adminListFileDatasource.readData();

        users.addAll(studentList.getStudents());
        users.addAll(advisorList.getAdvisors());
        users.addAll(facultyOfficerList.getFacultyOfficers());
        users.addAll(departmentOfficerList.getDepartmentOfficers());
        users.addAll(adminList.getAdmins());

        return users;
    }

    public void writeUser(UserList userList) {
        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        facultyOfficerListFileDatasource = new FacultyOfficerListFileDatasource("data","role","faculty-officer.csv");
        departmentOfficerListFileDatasource = new DepartmentOfficerListFileDatasource("data","role","department-officer.csv");
        adminListFileDatasource = new AdminListFileDatasource("data","role","admin.csv");

        for(User user : userList.users) {
            if(user.getRole().equals("นักศึกษา")) {
                studentList.addNewStudentObject((Student)user);
            }else if(user.getRole().equals("อาจารย์ที่ปรึกษา")){
                advisorList.addNewAdvisorObject((Advisor)user);
            }else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา")){
                departmentOfficerList.addNewDepartmentOfficerObject((DepartmentOfficer)user);
            }else if(user.getRole().equals("เจ้าหน้าที่คณะ")){
                facultyOfficerList.addNewFacultyOfficerObject((FacultyOfficer)user);
            }else if(user.getRole().equals("ผู้ดูแลระบบ")){
                adminList.addNewAdminObject((Admin)user);
            }
        }

        studentListFileDatasource.writeData(studentList);
        advisorListFileDatasource.writeData(advisorList);
        facultyOfficerListFileDatasource.writeData(facultyOfficerList);
        departmentOfficerListFileDatasource.writeData(departmentOfficerList);
        adminListFileDatasource.writeData(adminList);
    }

    public User findUserByUsername(String username) {
        for (User user : users) {
            if (user.isUsername(username)) {
                return user;
            }
        }
        return null;
    }

    public User findUserByUuid(UUID uuid) {
        for (User user : users) {
            if (user.isUuid(uuid)) {
                return user;
            }
        }
        return null;
    }

    public int countUserWithoutAdmin(){
        int count = 0;
        for (User user : users) {
            if(user instanceof Admin) {
                continue;
            }
            count += 1;
        }
        return count;
    }

    public int countUserByFaculty(UUID facultyUuid){
        int count = 0;
        for (User user : users) {
            if(user instanceof Admin) {
                count += 0;
            } else if(user instanceof Student) {
                if(((Student)user).getFacultyUuid().equals(facultyUuid)){
                    count += 1;
                }
            } else if(user instanceof Advisor) {
                if(((Advisor)user).getFacultyUuid().equals(facultyUuid)){
                    count += 1;
                }
            } else if(user instanceof DepartmentOfficer) {
                if(((DepartmentOfficer)user).getFacultyUuid().equals(facultyUuid)){
                    count += 1;
                }
            } else if(user instanceof FacultyOfficer) {
                if(((FacultyOfficer)user).getFacultyUuid().equals(facultyUuid)){
                    count += 1;
                }
            }

        }
        return count;
    }

    public int countUserByDepartment(UUID departmentUuid){
        int count = 0;
        for (User user : users) {
            if(user instanceof Admin) {
                count += 0;
            } else if(user instanceof Student) {
                if(((Student)user).getDepartmentUuid().equals(departmentUuid)){
                    count += 1;
                }
            } else if(user instanceof Advisor) {
                if(((Advisor)user).getDepartmentUuid().equals(departmentUuid)){
                    count += 1;
                }
            } else if(user instanceof DepartmentOfficer) {
                if(((DepartmentOfficer)user).getDepartmentUuid().equals(departmentUuid)){
                    count += 1;
                }
            } else if(user instanceof FacultyOfficer) {
                count += 0;
            }

        }
        return count;
    }

    public User login(String username, String password) {
        User exist = findUserByUsername(username);
        if(exist != null && exist.validatePassword(password)) {
            return exist;
        }
        return null;
    }

    public void sort(Comparator<User> comparator) {
        Collections.sort(users, comparator);
    }

    public ArrayList<User> getUsers() {
        return users;
    }

}
