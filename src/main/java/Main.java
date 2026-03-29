import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DataLoader loader = new DataLoader();

        try {
            loader.load("perceptron.data");
        } catch (Exception e) {
            System.out.println("Error loading training data: " + e.getMessage());
            return;
        }

        System.out.println("Loaded " + loader.getFeatures().size() + " training samples.");
        System.out.println("Number of features: " + loader.getNumFeatures());

        System.out.print("Enter learning rate (e.g. 0.01): ");
        double lr = Double.parseDouble(scanner.nextLine().trim());

        int iterations = 10;
        Perceptron perceptron = new Perceptron(loader.getNumFeatures(), lr);
        System.out.println("\nTraining...");
        perceptron.train(loader.getFeatures(), loader.getLabels(), iterations);
        System.out.println("Training complete.\n");

        DataLoader testLoader = new DataLoader();
        try {
            testLoader.load("perceptron.test.data");
        } catch (Exception e) {
            System.out.println("Error loading test data: " + e.getMessage());
            return;
        }

        int correct = 0;
        for (int i = 0; i < testLoader.getFeatures().size(); i++) {
            int predicted = perceptron.predict(testLoader.getFeatures().get(i));
            if (predicted == testLoader.getLabels().get(i)) correct++;
        }

        double accuracy = (double) correct / testLoader.getFeatures().size() * 100.0;
        System.out.println("Test Accuracy: " + correct + "/" + testLoader.getFeatures().size() + " = " + accuracy + "%");

        System.out.println("Manual Classification");
        System.out.println("Enter feature values to classify (or type 'exit' to quit).");

        while (true) {
            double[] input = new double[loader.getNumFeatures()];
            boolean quit = false;

            for (int i = 0; i < loader.getNumFeatures(); i++) {
                System.out.print("  Feature " + (i + 1) + ": ");
                String val = scanner.nextLine().trim();
                if (val.equalsIgnoreCase("exit")) {
                    quit = true;
                    break;
                }
                try {
                    input[i] = Double.parseDouble(val);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    i--;
                }
            }

            if (quit) break;

            int result = perceptron.predict(input);
            System.out.println("  → Predicted class: " + result + "\n");
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}