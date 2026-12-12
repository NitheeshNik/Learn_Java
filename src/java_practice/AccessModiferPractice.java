public class AccessModiferPractice {

}

class Student {
    private int marks;

    public int getMarks() {
        return marks;
    }

    public boolean setMarks(int newMarks) {
        if (newMarks >= 0 && newMarks <= 100) {
            marks = newMarks;
            return true;
        } else {
            return false;
        }
    }

}

class Main {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Set 80 : " + (s.setMarks(80) ? "accepted" : "rejected"));
        System.out.println("Set 150 : " + (s.setMarks(150) ? "accepted" : "rejected"));
        System.out.println("Marks   : " + s.getMarks());
    }
}