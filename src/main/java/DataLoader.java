import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    private List<double[]> features = new ArrayList<>();
    private List<Integer> labels = new ArrayList<>();
    private String firstClass = null;

    public void load(String filePath) throws IOException {
        features.clear();
        labels.clear();
        firstClass = null;

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(",");
            int numFeatures = parts.length - 1;
            double[] x = new double[numFeatures];

            for (int i = 0; i < numFeatures; i++) {
                x[i] = Double.parseDouble(parts[i].trim());
            }

            String labelStr = parts[parts.length - 1].trim();
            int label;
            if (firstClass == null) {
                firstClass = labelStr;
                label = 0;
            } else {
                label = labelStr.equals(firstClass) ? 0 : 1;
            }

            features.add(x);
            labels.add(label);
        }

        br.close();
    }

    public List<double[]> getFeatures() {
        return features;
    }

    public List<Integer> getLabels() {
        return labels;
    }

    public int getNumFeatures() {
        if (features.isEmpty()) return 0;
        return features.get(0).length;
    }
}