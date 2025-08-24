import java.util.Scanner;

public class BmiCalculator {
    public static String[][] computeBmiAndStatus(double[][] personData) {
        String[][] bmiData = new String[personData.length][4];
        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][0];
            double heightCm = personData[i][1];
            double heightM = heightCm / 100;
            double bmi = weight / (heightM * heightM);
            String status;

            if (bmi <= 18.4) {
                status = "Underweight";
            } else if (bmi <= 24.9) {
                status = "Normal";
            } else if (bmi <= 39.9) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            bmiData[i][0] = String.valueOf(personData[i][0]);
            bmiData[i][1] = String.valueOf(personData[i][1]);
            bmiData[i][2] = String.format("%.2f", bmi);
            bmiData[i][3] = status;
        }
        return bmiData;
    }

    public static void displayBmiTable(String[][] bmiData) {
        System.out.println("Height(cm)\tWeight(kg)\tBMI\tStatus");
        for (String[] data : bmiData) {
            System.out.printf("%-10s\t%-10s\t%-10s\t%-10s%n", data[1], data[0], data[2], data[3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] personData = new double[2][2];

        System.out.println("Enter height (cm) and weight (kg) for 2 people:");
        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Height (cm): ");
            personData[i][1] = scanner.nextDouble();
            System.out.print("Weight (kg): ");
            personData[i][0] = scanner.nextDouble();
        }

        String[][] results = computeBmiAndStatus(personData);
        displayBmiTable(results);

        scanner.close();
    }
}