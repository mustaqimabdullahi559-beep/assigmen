
import  java.util.Scanner;
public class job {


        public String jobID;
        public String studentName;
        public String documentName;
        public int pages;

        public job(String jobID, String studentName,
                        String documentName, int pages) {

            this.jobID = jobID;
            this.studentName = studentName;
            this.documentName = documentName;
            this.pages = pages;
        }

        public void displayJob() {

            System.out.println("Job ID: " + jobID);
            System.out.println("Student Name: " + studentName);
            System.out.println("Document Name: " + documentName);
            System.out.println("Pages: " + pages);
        }
    }

