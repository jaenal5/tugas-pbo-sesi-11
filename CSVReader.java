import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void main(String[] args) {

        String csvFile = "students.csv";
        String line;
        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            while ((line = br.readLine()) != null) {

                System.out.println(line);

                jumlahBaris++;
            }

            System.out.println();
            System.out.println("Jumlah baris = " + jumlahBaris);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}