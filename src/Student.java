public abstract class Student {
    // 3 private members
    private String name;
    private int ID;
    private int yearAdmitted;

    // Constructor
    public Student(String name, int ID, int yearAdmitted) {
        this.name = name;
        this.ID = ID;
        this.yearAdmitted = yearAdmitted;
    }

    // Getters (optional but useful for subclass)
    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public int getYearAdmitted() {
        return yearAdmitted;
    }

    // toString method
    @Override
    public String toString() {
        return "Name: " + name +
               "\nID: " + ID +
               "\nYear Admitted: " + yearAdmitted;
    }

    // Abstract method
    public abstract int getRemainingHrs();
}
