/*Problem Statement:
Students are expected to solve a problem statement to demonstrate the use of data structures like Array,
strings, and Vector
Sample statements:
• Write a Java program that uses arrays to store the marks of 5 students and finds the average.
•Use HashMap to store and display student names with their roll numbers
 */

 import java.util.*;
class assignment5 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // Array Example: marks of 5 students
        int marks[] = new int[5];
        int sum = 0;

        System.out.println("Enter marks of 5 students:");
        for(int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
            sum = sum + marks[i];
        }

        double avg = sum / 5.0;
        System.out.println("Average marks = " + avg);

        // String Example
        System.out.println("Enter your name:");
        sc.nextLine(); 
        String name = sc.nextLine();
        System.out.println("Your name in capital: " + name.toUpperCase());

        // HashMap Example
        HashMap<Integer, String> map = new HashMap<>();
        System.out.println("Enter 3 students roll no and names:");
        for(int i = 0; i < 3; i++) {
            int roll = sc.nextInt();
            String nm = sc.next();
            map.put(roll, nm);
        }

        System.out.println("Roll No  Name");
        for(Map.Entry<Integer,String> e : map.entrySet()) {
            System.out.println(e.getKey() + "  " + e.getValue());
        }

        // Vector Example
        Vector<String> v = new Vector<>();
        System.out.println("Enter 3 friend names:");
        for(int i = 0; i < 3; i++) {
            v.add(sc.next());
        }

        System.out.println("Friends:");
        for(int i = 0; i < v.size(); i++) {
            System.out.println(v.get(i));
        }

        sc.close();
    }
}
