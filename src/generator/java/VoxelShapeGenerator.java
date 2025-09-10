import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.squareup.javapoet.*;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.processing.Generated;
import javax.lang.model.element.Modifier;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

public class VoxelShapeGenerator {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static void generate(File resourceDirectory, File outputFile) throws IOException {
        var classBuilder = TypeSpec.classBuilder("BlockShapes")
                .addModifiers(Modifier.PUBLIC);
        classBuilder.addAnnotation(AnnotationSpec.builder(Generated.class)
                .addMember("value", "\"VoxelShapeGenerator\"")
                .addMember("date", '"' + LocalDateTime.now().toString() + '"')
                .build());
        classBuilder.addMethod(rotateShapeMethod());
        classBuilder.addMethod(offsetShapeMethod());
        for(var json : Objects.requireNonNull(resourceDirectory.listFiles((dir, name) -> name.endsWith(".json")))) {
            try {
                var fieldName = json.getName().replace(".json", "").toUpperCase(Locale.ROOT);
                var field = createField(fieldName, json);
                classBuilder.addField(field);
                if(json.getName().equals("community_center.json")) {
                    for (int dy = -1; dy <= 0; dy++)  for (int dx = -1; dx <= 1; dx++)  {
                        for(var direction : Direction.Plane.HORIZONTAL) {
                            field = createField(fieldName, (Iterator<Object>) (Iterator<?>) ImmutableList.of(new Vec3i(dx, dy, 0), direction).iterator());
                            classBuilder.addField(field);
                        }
                    }
                } else {
                    for(var direction : Direction.Plane.HORIZONTAL) {
                        field = createField(fieldName, (Iterator<Object>) (Iterator<?>) ImmutableList.of(direction).iterator());
                        classBuilder.addField(field);
                    }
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
    private static MethodSpec rotateShapeMethod() {
        var builder = MethodSpec.methodBuilder("rotateShape")
                .addModifiers(Modifier.PRIVATE, Modifier.STATIC)
                .returns(VoxelShape.class)
                .addParameter(VoxelShape.class, "shape")
                .addParameter(Direction.class, "from")
                .addParameter(Direction.class, "to");
        builder.addCode("""
if (from == to) {
  return shape;
}
int steps = (to.get2DDataValue() - from.get2DDataValue() + 4) % 4;
$T result = $T.empty();
for ($T box : shape.toAabbs()) {
  double x1 = box.minX, y1 = box.minY, z1 = box.minZ;
  double x2 = box.maxX, y2 = box.maxY, z2 = box.maxZ;
  for (int i = 0; i < steps; i++) {
    double tmpX1 = x1, tmpX2 = x2;
    x1 = 1 - z2;
    x2 = 1 - z1;
    z1 = tmpX1;
    z2 = tmpX2;
  }
  result = $T.or(result, $T.box(x1, y1, z1, x2, y2, z2));
}
return result;
""", VoxelShape.class, Shapes.class, AABB.class, Shapes.class, Shapes.class);
        return builder.build();
    }

    private static MethodSpec offsetShapeMethod() {
        var builder = MethodSpec.methodBuilder("offsetShape")
                .addModifiers(Modifier.PRIVATE, Modifier.STATIC)
                .returns(VoxelShape.class)
                .addParameter(VoxelShape.class, "shape")
                .addParameter(float.class, "dx")
                .addParameter(float.class, "dy")
                .addParameter(float.class, "dz");
        builder.addCode("""
$T result = $T.empty();
for ($T box : shape.toAabbs()) {
  result = $T.or(result, $T.box(box.minX + dx, box.minY + dy, box.minZ + dz,
                             box.maxX + dx, box.maxY + dy, box.maxZ + dz));
}
return result;
""", VoxelShape.class, Shapes.class, AABB.class, Shapes.class, Shapes.class);
        return builder.build();
    }

    private static FieldSpec createField(String fieldName, File json) throws IOException {
        try (var reader = new FileReader(json)) {
            var builder = FieldSpec.builder(VoxelShape.class,
                    fieldName,
                    Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL);

            var root = GSON.fromJson(reader, JsonObject.class);
            if (!root.has("elements")) {
                throw new IllegalArgumentException("Invalid JSON structure in file: " + json.getName());
            }

            var elements = root.getAsJsonArray("elements");
            if (elements.isEmpty()) {
                builder.initializer("$T.empty()", Shapes.class);
            } else {
                CodeBlock.Builder shapeBuilder = CodeBlock.builder();
                shapeBuilder.add("$T.or(", Shapes.class);
                for (int i = 0; i < elements.size(); i++) {
                    var el = elements.get(i).getAsJsonObject();
                    var from = el.getAsJsonArray("from");
                    var to = el.getAsJsonArray("to");

                    shapeBuilder.add("\n  $T.box($Lf, $Lf, $Lf, $Lf, $Lf, $Lf)",
                            Block.class,
                            from.get(0).getAsFloat(),
                            from.get(1).getAsFloat(),
                            from.get(2).getAsFloat(),
                            to.get(0).getAsFloat(),
                            to.get(1).getAsFloat(),
                            to.get(2).getAsFloat());

                    if (i < elements.size() - 1) {
                        shapeBuilder.add(",");
                    }
                }
                shapeBuilder.add("\n)");
                builder.initializer(shapeBuilder.build());
            }
            return builder.build();
        }
    }
    private static FieldSpec createField(String fieldName, Iterator<Object> elementIterator) {
        var fieldSuffix = new StringBuilder();
        var initializer = "";
        while(elementIterator.hasNext()) {
            var elem = elementIterator.next();
            if (elem instanceof Direction direction) {
                fieldSuffix.append("_");
                fieldSuffix.append(direction.getName().toUpperCase(Locale.ROOT));
                initializer = "rotateShape(" + (initializer.isEmpty() ? fieldName : initializer) + ", Direction.NORTH, Direction." + direction.name() + ")";
                continue;
            }
            if (elem instanceof Vec3i offset) {
                fieldSuffix.append("_OFFSET_");
                fieldSuffix.append(fieldToString(offset.getX())).append("_");
                fieldSuffix.append(fieldToString(offset.getY())).append("_");
                fieldSuffix.append(fieldToString(offset.getZ()));
                initializer = "offsetShape(" + (initializer.isEmpty() ? fieldName : initializer) + ", " + offset.getX() + "f, " + offset.getY() + "f, " + offset.getZ() + "f)";
                continue;
            }
            throw new IllegalArgumentException("Unsupported element type: " + elem.getClass().getName());
        }

        return FieldSpec.builder(VoxelShape.class,
                fieldName + fieldSuffix,
                Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)
                .initializer(initializer.toString(), Shapes.class)
                .build();
    }

    private static String fieldToString(Object value) {
        return value.toString().replace("-", "NEG");
    }
}