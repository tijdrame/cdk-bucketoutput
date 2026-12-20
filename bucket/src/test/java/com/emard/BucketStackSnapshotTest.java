package com.emard;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Test;
import software.amazon.awscdk.App;
import software.amazon.awscdk.assertions.Template;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BucketStackSnapshotTest {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    @Test
    public void testBucketStackSnapshot() throws IOException {
        // 1. Synthétiser la Stack
        App app = new App();
        BucketStack stack = new BucketStack(app, "TestBucketStack");
        Template template = Template.fromStack(stack);

        // Convertir le template CloudFormation en JsonNode formaté
        JsonNode actualJson = MAPPER.valueToTree(template.toJSON());

        // 2. Définir l'emplacement du fichier snapshot de référence
        Path snapshotPath = Paths.get("src", "test", "resources", "snapshots", "BucketStack.json");

        // 3. Créer ou mettre à jour le snapshot si le fichier n'existe pas
        //    ou si on lance Maven avec -DupdateSnapshots=true
        boolean updateSnapshots = Boolean.getBoolean("updateSnapshots");
        if (updateSnapshots || !Files.exists(snapshotPath)) {
            Files.createDirectories(snapshotPath.getParent());
            MAPPER.writeValue(snapshotPath.toFile(), actualJson);
            return;
        }

        // 4. Comparer le template actuel avec le snapshot sauvegardé
        JsonNode expectedJson = MAPPER.readTree(snapshotPath.toFile());
        assertEquals(expectedJson, actualJson,
                "Le template CloudFormation ne correspond plus au snapshot. " +
                        "Si ce changement est volontaire, relancez avec : mvn test -DupdateSnapshots=true");
    }
}
