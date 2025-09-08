import java.io.File;
import java.io.IOException;

public class GeneratorMain {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: Generator <jsonDir> <outputDir>");
            return;
        }

        File jsonDir = new File(args[0]);
        File outputDir = new File(args[1]);

        if (!jsonDir.exists() || !jsonDir.isDirectory()) {
            System.out.println("JSON directory does not exist: " + jsonDir.getAbsolutePath());
            return;
        }

        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        try {
            VoxelShapeGenerator.generate(jsonDir, outputDir);
        } catch (IOException e) {
            System.err.println("Error generating voxel shapes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}