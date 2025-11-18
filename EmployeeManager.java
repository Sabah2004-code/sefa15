// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {

        // ===== Argument Count Check (Task #2) =====
        if (args.length != 1) {
            System.out.println("Error: Wrong number of arguments!");
            System.out.println("Usage examples:");
            System.out.println("  java EmployeeManager l");
            System.out.println("  java EmployeeManager s");
            System.out.println("  java EmployeeManager +Name");
            System.out.println("  java EmployeeManager ?Name");
            System.out.println("  java EmployeeManager uName");
            System.out.println("  java EmployeeManager dName");
            System.out.println("  java EmployeeManager c");
            return; // Stop execution
        }
        // ==========================================

        String command = args[0];

        // Load all employees for commands that read from file
        if (command.equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                String[] employees = employeeLine.split(",");

                for (String employee : employees) {
                    System.out.println(employee);
                }
            } catch (Exception ex) {}
            System.out.println("Data Loaded.");

        } else if (command.equals("s")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                String[] employees = employeeLine.split(",");

                Random random = new Random();
                int randomIndex = random.nextInt(employees.length);

                System.out.println(employees[randomIndex]);
            } catch (Exception ex) {}
            System.out.println("Data Loaded.");

        } else if (command.contains("+")) {

            System.out.println("Loading data ...");
            try {
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt", true));

                String newEmployeeName = command.substring(1);
                writer.write(", " + newEmployeeName);
                writer.close();
            } catch (Exception ex) {}
            System.out.println("Data Loaded.");

        } else if (command.contains("?")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                String[] employees = employeeLine.split(",");

                boolean found = false;
                String searchName = command.substring(1);

                for (String employee : employees) {
                    if (employee.equals(searchName)) {
                        System.out.println("Employee found!");
                        found = true;
                        break;
                    }
                }

            } catch (Exception ex) {}
            System.out.println("Data Loaded.");

        } else if (command.contains("c")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                char[] characters = employeeLine.toCharArray();

                boolean insideWord = false;
                int wordCount = 0;

                for (char ch : characters) {
                    if (ch == ' ') {
                        if (!insideWord) {
                            wordCount++;
                            insideWord = true;
                        } else {
                            insideWord = false;
                        }
                    }
                }

                System.out.println(wordCount + " word(s) found, total chars: " + characters.length);

            } catch (Exception ex) {}
            System.out.println("Data Loaded.");

        } else if (command.contains("u")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                String[] employees = employeeLine.split(",");

                String updateName = command.substring(1);

                for (int i = 0; i < employees.length; i++) {
                    if (employees[i].equals(updateName)) {
                        employees[i] = "Updated";
                    }
                }

                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt"));

                writer.write(String.join(",", employees));
                writer.close();
            } catch (Exception ex) {}
            System.out.println("Data Updated.");

        } else if (command.contains("d")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String employeeLine = reader.readLine();
                String[] employeesArray = employeeLine.split(",");

                String deleteName = command.substring(1);

                List<String> employeeList = new ArrayList<>(Arrays.asList(employeesArray));
                employeeList.remove(deleteName);

                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt"));

                writer.write(String.join(",", employeeList));
                writer.close();

            } catch (Exception ex) {}
            System.out.println("Data Deleted.");
        }
    }
}
