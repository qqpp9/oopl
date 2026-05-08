import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.chart.CategoryAxis;   // IMPORTANT

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;

public class PatientsAnalyticsApp extends Application {

    // Lists to hold raw data
    ArrayList<Double> ageList = new ArrayList<>();
    ArrayList<Double> hrList = new ArrayList<>();
    ArrayList<Double> bpList = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {

        // 1. Load Data
    	readCSV("src/patient_data.csv");  // Make sure file is in project folder

        // 2. Calculate Stats

        DescriptiveStatistics ageStats = new DescriptiveStatistics();
        for (Double age : ageList) {
            ageStats.addValue(age);
        }
        double meanAge = ageStats.getMean();

        DescriptiveStatistics hrStats = new DescriptiveStatistics();
        for (Double hr : hrList) {
            hrStats.addValue(hr);
        }
        double medianHR = hrStats.getPercentile(50);

        DescriptiveStatistics bpStats = new DescriptiveStatistics();
        for (Double bp : bpList) {
            bpStats.addValue(bp);
        }
        double stdDevBP = bpStats.getStandardDeviation();

        // 3. Labels
        Label statsLabel = new Label(
                "Avg Age: " + meanAge +
                "\nMedian HR: " + medianHR +
                "\nStd Dev BP: " + stdDevBP
        );

        // 4. Correct BarChart setup

        CategoryAxis xAxis = new CategoryAxis();   // FIXED
        xAxis.setLabel("Patient ID");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Age");

        BarChart<String, Number> ageChart = new BarChart<>(xAxis, yAxis);  // FIXED

        XYChart.Series<String, Number> dataSeries = new XYChart.Series<>(); // FIXED
        dataSeries.setName("Ages");

        for (int i = 0; i < ageList.size(); i++) {
            dataSeries.getData().add(
                    new XYChart.Data<>(String.valueOf(i + 1), ageList.get(i)) // FIXED
            );
        }

        ageChart.getData().add(dataSeries);

        // 5. Layout
        VBox layout = new VBox(10, statsLabel, ageChart);

        Scene scene = new Scene(layout, 800, 600);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Patient Data Analytics");
        primaryStage.show();
    }

    // Read CSV file
    public void readCSV(String filename) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                ageList.add(Double.parseDouble(data[1]));
                hrList.add(Double.parseDouble(data[2]));
                bpList.add(Double.parseDouble(data[3]));
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Main method
    public static void main(String[] args) {
        launch(args);
    }
}