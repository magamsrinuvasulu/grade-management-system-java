import java.util.*;
class GradeManagementSystem{
    private static String[] studentNames;
    private static double[][] studentMarks;
    private static final int MAX_STUDENT=100;
    private static final int SUBJECTS=6;
    private static int count=0;
    private static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){
        initializeArrays();
        boolean exit=true;
        while(exit){
            System.out.println("*-------Grade Management System:-------*");
            System.out.println("1.Add Student Marks");
            System.out.println("2.View All Student Details");
            System.out.println("3.Calculate Averages");
            System.out.println("4.Topper of the Class");
            System.out.println("5.Generate Report:");
            System.out.println("Enter the Choice");
            int choice=getValidInt(1,6);
            switch(choice){
                case 1:
                    addStudentMarks();
                    break;
                case 2:
                    viewStudentsDetails();
                    break;
                case 3:
                    calculateAverage();
                    break;
                case 4:
                    topPerformer();
                    break;
                case 5:
                    generateReport();
                    break;
                case 6:
                    exit=false;
                    break;
                default :
                  System.out.println("Invalid Chioce:");
            }
        }
    }
        private static void initializeArrays() {
            studentNames=new String[MAX_STUDENT];
            studentMarks=new double[MAX_STUDENT][SUBJECTS];
        }
        private static void addStudentMarks(){
            if(count>=MAX_STUDENT){
                return;
            }
        System.out.println("Enter the Student Name:");
        String name=sc.nextLine();
        studentNames[count]=name;
        String[] subjects={"ENGLISH","TELUGU","HINDI","MATHEMATICS","PHYSICS","CHEMISTRY"};
        System.out.println("Enter the subject marks(0-100):");
        for(int i=0;i<SUBJECTS;i++){
            System.out.println(subjects[i]+" ");
            double mark=getValidMarks();
            studentMarks[count][i]=mark;
        }
        count++;
        System.out.println("Successfully Add new Student Marks");
        }
        private static void viewStudentsDetails(){
            System.out.println("--------ALL STUDENTS DETAILS:-------");
            if(count==0){
                return;
            }

    for(int i = 0; i < count; i++) {
        double average = calculateStudentAverage(i);
        String grade = getGrade(average);

        System.out.println("\nStudent Name : " + studentNames[i]);

        System.out.println("ENGLISH      : " + studentMarks[i][0]);
        System.out.println("TELUGU       : " + studentMarks[i][1]);
        System.out.println("HINDI        : " + studentMarks[i][2]);
        System.out.println("MATHEMATICS  : " + studentMarks[i][3]);
        System.out.println("PHYSICS      : " + studentMarks[i][4]);
        System.out.println("CHEMISTRY    : " + studentMarks[i][5]);

        System.out.printf("Average      : %.2f%n", average);
        System.out.println("Grade        : " + grade);
        System.out.println("----------------------------------");
    }
}
        private static double calculateStudentAverage(int index){
            double sum=0;
            for(int i=0;i<SUBJECTS;i++){
                sum=sum+studentMarks[index][i];
            }
            return sum/SUBJECTS;
        }
        private static void calculateAverage(){
            System.out.println("*-----Student Average------*");
            for(int i=0;i<count;i++){
                double average=calculateStudentAverage(i);
                String grade=getGrade(average);
                System.out.printf("%-20s: Average = %.2f, Grade = %s\n",studentNames[i],average,grade);
            }
        }
        private static String getGrade(double average){
            if(average>=90){
                return "A+";
            }
            else if(average>=80&&average<90){
                return "A";
            }
            else if(average>=70&&average<80){
                return "B+";
            }
            else if(average>=60&&average<70){
                return "B";
            }
            else if(average>=50&&average<60){
                return "C";
            }
            else if(average>=35&&average<50){
                return "D";
            }
            else{
                return "FAIL";
            }
        }
        private static int getValidInt(int min,int max){
            int value;
            while(true){
            try{
                    value=sc.nextInt();
                    sc.nextLine();
                    if(value>=min&&value<=max){
                        return value;
                    }else{
                        System.out.printf("Enter a marks between %d and %d: ", min, max);
                    }
            }catch(Exception e){
                System.out.println("Invalid Input!please enter a marks");
                sc.nextLine();
            }
        }
    }
    private static double getValidMarks() {
        double mark;
        while(true) {
            try {
                mark = sc.nextDouble();
                sc.nextLine(); // Consume newline
                if(mark >= 0 && mark <= 100) {
                    return mark;
                } else {
                    System.out.print("Marks must be between 0 and 100. Please re-enter: ");
                }
            } catch(Exception e) {
                System.out.print("Invalid input! Please enter a number: ");
                sc.nextLine(); // Clear invalid input
            }
        }
    }
    private static void topPerformer() {
    if (count == 0) {
        System.out.println("No student records available.");
        return;
    }

    int topperIndex = 0;
    double highestAverage = calculateStudentAverage(0);

    for (int i = 1; i < count; i++) {
        double average = calculateStudentAverage(i);

        if (average > highestAverage) {
            highestAverage = average;
            topperIndex = i;
        }
    }

    System.out.println("\n----- TOPPER OF THE CLASS -----");
    System.out.println("Student Name : " + studentNames[topperIndex]);
    System.out.printf("Average Marks : %.2f%n", highestAverage);
    System.out.println("Grade : " + getGrade(highestAverage));
}
private static void generateReport() {
    if (count == 0) {
        System.out.println("No student records available.");
        return;
    }

    System.out.println("\n========== STUDENT REPORT ==========");

    String[] subjects = {
        "ENGLISH", "TELUGU", "HINDI",
        "MATHEMATICS", "PHYSICS", "CHEMISTRY"
    };

    for (int i = 0; i < count; i++) {
        System.out.println("\nStudent Name : " + studentNames[i]);

        double total = 0;

        for (int j = 0; j < SUBJECTS; j++) {
            System.out.println(subjects[j] + " : " + studentMarks[i][j]);
            total += studentMarks[i][j];
        }

        double average = total / SUBJECTS;

        System.out.printf("Average : %.2f%n", average);
        System.out.println("Grade   : " + getGrade(average));

        if (average >= 35) {
            System.out.println("Result  : PASS");
        } else {
            System.out.println("Result  : FAIL");
        }

        System.out.println("-----------------------------------");
    }
}
}
