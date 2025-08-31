import java.util.Scanner;
    public class StudentGradingSystem {
        public static void main(String[]args){
             Scanner scanner = new Scanner(System.in);
             System.out.println();
             System.out.print("Enter the name of the student: ");
             String name = scanner.nextLine();
             System.out.print("Enter the registeration number of the student:");
             String registrationNumber =scanner.nextLine();
             System.out.print("Enter the class of the student: ");
             String className = scanner.nextLine();
             String[]availableSubjects = {"MATHEMATICS","PHYSICS","CHEMISTRY","ENGLISH","HISTORY","GEOGRAPHY","COMPUTER SCIENCE","BIOLOGY"};
             //Showing the available subjects 
            System.out.println();
            System.out.println("===================The Available Subjects are========================= ");
           for(int i = 0; i < availableSubjects.length; i++) {
            System.out.println((i+1) + "."  + availableSubjects[i]);
           }
            System.out.println("==================================");
            System.out.print("Enter the number of subjects you want to get the grades for: ");
            int numberOfSubjects = scanner.nextInt();
            scanner.nextLine(); 
            String[]subjects = new String[numberOfSubjects];
            int[]allotedMarks = new int[numberOfSubjects];
            int[]maximumMarks = new int[numberOfSubjects];
            char[]grades = new char[numberOfSubjects];
            System.out.println();
            System.out.print("Enter the index number of the subject you want to select from the available subjects list above: ");
            System.out.println();

            for(int i =0; i<numberOfSubjects; i++){
                System.out.print("Enter the index of subject " + (i+1) + ": ");
                int selectedSubjectIndex = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                subjects[i] = availableSubjects[selectedSubjectIndex - 1];
                System.out.println("Selected subject: " + subjects[i]);
                System.out.print("Enter the Maximum Marks of "+ subjects[i] + ": ");
                maximumMarks[i] = scanner .nextInt();
                System.out.println("Enter the Alloted Marks of "+ subjects[i] + ": ");
                allotedMarks[i] = scanner.nextInt();
                 double percentage = ((double)allotedMarks[i] / maximumMarks[i]) * 100;
                 if(percentage >= 90){
                    grades[i] = 'A';
                 }else if(percentage >= 80){
                    grades[i] = 'B';
                 }else if(percentage >= 70){
                    grades[i] = 'C';
                    }else if(percentage >= 60){
                    grades[i] = 'D';
                    }else if(percentage >= 50){
                    grades[i] = 'E';
                    }else{
                    grades[i] = 'F';   
                    }

                }
                System.out.println();
                System.out.println("================================= STUDENT REPORT CARD ============================================");
                System.out.println(" --------------------------------------STUDENT DETAILS----------------------------------------");
                System.out.println("NAME OF THE STUDENT: " + name);
                System.out.println("REGISTARATION NUMBER: " + registrationNumber);
                System.out.println("CLASS: " + className);
                System.out.println("-----------------------------------------------------");
                System.out.println("-------------------------------------- SUBJECTS DETAILS AND GRADES----------------------------------");
                for(int i = 0; i<numberOfSubjects; i++) {
                System.out.println("Subject: " + subjects[i]);
                System.out.println("Alloted Marks: " + allotedMarks[i] + "/" + maximumMarks[i]);
                System.out.println("Grade: " + grades[i]);
                System.out.println("-----------------------------------------------------");
                System.out.println("==================================== END OF REPORT CARD ==========================================");
            } 
               System.out.println("=====================================================");
                scanner.close();

        }

    }
