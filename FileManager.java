
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Scanner;

public class FileManager {

    public static void createExamCDate(String fileName, Student s){

        try (FileWriter fw = new FileWriter("Data/"+fileName+".csv");
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            String header = "Name,Age,State,State Got, Seat No";
            String row = String.join(",", s.getStudentDetails());

            out.println(header);
            out.println(row);
        } catch (IOException e) {
            System.out.println(e);
        }

    }


        public static void addToExamCDate(String fileName, Student s) {
            try (FileWriter fw = new FileWriter("Data/"+fileName+".csv", true);
                 BufferedWriter bw = new BufferedWriter(fw);
                 PrintWriter out = new PrintWriter(bw)) {

                String row = String.join(",", s.getStudentDetails());

                out.println(row);
            } catch (IOException e) {
                System.out.println(e);
            }
    }

    public static void readExamCDate(String state, Date date) {
        String fileName = "Data/"+state+"-"+date.showDate()+".csv";

        try (Scanner scanner = new Scanner(new File(fileName))) {
            if (scanner.hasNextLine()) scanner.nextLine();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] studentDatas = line.split(",");

                System.out.println(Arrays.toString(studentDatas));
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }

        public static int getLatestOcc(String state, Date date) {
        String fileName = "Data/"+state+"-"+date.showDate()+".csv";
        int lastSeat = 0;

        try (Scanner scanner = new Scanner(new File(fileName))) {
            if (scanner.hasNextLine()) scanner.nextLine();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) continue;

                String[] studentDatas = line.split(",");
                if (studentDatas.length >= 5) {
                    lastSeat = Integer.parseInt(studentDatas[4].trim());
                }
            }
        } catch (FileNotFoundException e) {
            return 0;
        } catch (Exception e) {
            System.out.println(e);
        }
        return lastSeat;
    }


    public static void removeExamCDate(String state, Date date) {
        String fileName = "Data/"+state+"-"+date.showDate()+".csv";
        Path path = Paths.get(fileName);

        try {
            Files.delete(path);
        } catch (Exception e) {
            System.out.println(e);
        }

    }





}
