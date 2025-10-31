public class StudentMember extends Member {
    private String course;

    public StudentMember(String memberId, String name, String course) {
        super(memberId, name);
        this.course = course;
    }

    @Override
    public void showMemberInfo() {
        System.out.println("Student ID: " + memberId + ", Name: " + name + ", Course: " + course);
    }
}
