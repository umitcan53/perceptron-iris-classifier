import java.util.List;

public class Perceptron {

    private double[] weights;
    private double bias;
    private double learningRate;

    public Perceptron(int numFeatures, double learningRate) {
        this.learningRate = learningRate;
        weights = new double[numFeatures];

        for (int i = 0; i < numFeatures; i++) {
            weights[i] = Math.random();
        }
        bias = Math.random();
    }

    public int predict(double[] x) {
        double sum = bias;
        for (int i = 0; i < weights.length; i++) {
            sum += weights[i] * x[i];
        }
        return sum >= 0 ? 1 : 0;
    }

    public void train(List<double[]> X, List<Integer> y, int iterations) {
        for (int iteration = 0; iteration < iterations; iteration++) {
            for (int i = 0; i < X.size(); i++) {
                double[] x = X.get(i);
                int actual = y.get(i);
                int predicted = predict(x);
                int error = actual - predicted;

                if (error != 0) {
                    for (int j = 0; j < weights.length; j++) {
                        weights[j] += learningRate * error * x[j];
                    }
                    bias += learningRate * error;
                }
            }
        }
    }
}