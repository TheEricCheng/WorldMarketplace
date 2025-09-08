import com.squareup.javapoet.*;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.lang.model.element.Modifier;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class VoxelShapeGenerator {
    public static void generate(File resourceDirectory, File outputFile) throws IOException {
        var classBuilder = TypeSpec.classBuilder("VoxelShapes");
        for(var json : Objects.requireNonNull(resourceDirectory.listFiles((dir, name) -> name.endsWith(".json")))) {
            try {
                for(var direction : Direction.Plane.HORIZONTAL) {
                    var field = processFile(json, direction);
                    classBuilder.addField(field);
                }
            } catch (Exception e) {
                System.err.println("Unexpected error processing file: " + json.getName());
                e.printStackTrace();
            }
        }
        var clazz = classBuilder.build();
        var java = JavaFile.builder("com.awwwsl.worldmarketplace", clazz).build();
        java.writeTo(outputFile);
    }
    private static FieldSpec processFile(File json, Direction direction) {
        var builder = FieldSpec.builder(VoxelShape.class,
            json.getName().replace(".json", "").toUpperCase() + "_" + direction.name(),
            Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL);


        builder.initializer("null");

        return builder.build();
    }
}