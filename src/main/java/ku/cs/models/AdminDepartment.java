package ku.cs.models;

public class AdminDepartment {
    private String idDepartment;
    private String nameDepartment;
    private String nameFaculty;

    public void Department(String idDepartment, String nameDepartment, String nameFaculty) {
        this.idDepartment = idDepartment;
        this.nameDepartment = nameDepartment;
        this.nameFaculty = nameFaculty;
    }

    public String getIdDepartment() {
        return idDepartment;
    }

    public String getNameDepartment() {
        return nameDepartment;
    }

    public String getNameFaculty() {
        return nameFaculty;
    }

}
