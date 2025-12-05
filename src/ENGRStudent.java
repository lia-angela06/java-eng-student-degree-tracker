public class ENGRStudent extends Student {
    // 3 final private members with fixed values
    private final int MATHSCHRS = 32;
    private final int MAJOR_HRS = 66;
    private final int GenEdHrs = 29;

    // 3 private members for hours taken
    private int mathScHrs;
    private int majorHrs;
    private int genEdHrs;

    // Constructor
    public ENGRStudent(String name, int ID, int yearAdmitted) {
        super(name, ID, yearAdmitted);
        this.mathScHrs = 0;
        this.majorHrs = 0;
        this.genEdHrs = 0;
    }

    // Setters and getters

    public void setMathScHrs(int mathScHrs) {
        this.mathScHrs = mathScHrs;
    }

    public int getMathScHrs() {
        return mathScHrs;
    }

    public void setMajorHrs(int majorHrs) {
        this.majorHrs = majorHrs;
    }

    public int getMajorHrs() {
        return majorHrs;
    }

    public void setGenEdHrs(int genEdHrs) {
        this.genEdHrs = genEdHrs;
    }

    public int getGenEdHrs() {
        return genEdHrs;
    }

    // Implement abstract method: getRemainingHrs
    @Override
    public int getRemainingHrs() {
        int totalRequired = MATHSCHRS + MAJOR_HRS + GenEdHrs;
        int totalTaken = mathScHrs + majorHrs + genEdHrs;
        return totalRequired - totalTaken;
    }

    // Override toString
    @Override
    public String toString() {
    String result = "";
    result += "Name: " + getName() + "\n";
    result += "ID: " + getID() + "\n";
    result += "Year Admitted: " + getYearAdmitted() + "\n";
    result += "Math and Science Hours Taken: " + mathScHrs + "\n";
    result += "Major Hours Taken: " + majorHrs + "\n";
    result += "General Ed Hours Taken: " + genEdHrs + "\n";
    result += "Hours remaining: " + getRemainingHrs();
    return result;
}
}