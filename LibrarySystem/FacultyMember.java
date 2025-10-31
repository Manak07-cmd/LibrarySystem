public class FacultyMember extends Member {
    private String department;

    public FacultyMember(String memberId, String name, String department) {
        super(memberId, name);
        this.department = department;
    }

    @Override
    public void showMemberInfo() {
        System.out.println("Faculty ID: " + memberId + ", Name: " + name + ", Department: " + department);
    }
}
