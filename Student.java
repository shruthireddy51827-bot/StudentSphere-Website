public class Student {

    private String usn;
    private String name;
    private String branch;
    private int semester;
    private String email;
    private String phone;

    public Student(String usn, String name, String branch,
                   int semester, String email, String phone) {

        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
        this.email = email;
        this.phone = phone;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSemester() {
        return semester;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

