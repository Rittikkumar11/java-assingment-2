class Student {

int rollNo;
String name;
int marks1, marks2, marks3;

void acceptDetails(int r, String n, int m1, int m2, int m3) {
rollNo = r;
name = n;
marks1 = m1;
marks2 = m2;
marks3 = m3;
}

int calculateTotal() {
return marks1 + marks2 + marks3;
}

double calculatePercentage() {
return calculateTotal() / 3.0;
}

void displayResult() {

double percentage = calculatePercentage();

System.out.println("Roll No: " + rollNo);
System.out.println("Name: " + name);
System.out.println("Total: " + calculateTotal());
System.out.println("Percentage: " + percentage);

        if (percentage >= 90)
            System.out.println("Grade: A+");
        else if (percentage >= 80)
            System.out.println("Grade: A");
        else if (percentage >= 70)
            System.out.println("Grade: B");
        else if (percentage >= 60)
            System.out.println("Grade: C");
        else if (percentage >= 50)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");
    }
}

class StudentResult {
public static void main(String[] args) {

Student s1 = new Student();
Student s2 = new Student();

s1.acceptDetails(101, "ritik", 80, 75, 90);
s2.acceptDetails(102, "Amit", 65, 70, 60);

        s1.displayResult();
        s2.displayResult();
    }
}