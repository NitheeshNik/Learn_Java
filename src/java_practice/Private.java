class Student {
    private int marks;
    public String name;

    public void setMarks(int newMarks) {
        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid marks: " + newMarks);
        } else {
            marks = newMarks;
        }
    }

    public int getMarks() {
        return marks;

    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Arun";
        s.setMarks(150);
        s.setMarks(80);
        System.out.println(s.name + " : " + s.getMarks());
    }
}
