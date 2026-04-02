package edu.campus;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StructureSmokeTest {

    @Test
    void requiredProjectFilesExist() {
        assertTrue(Files.exists(Path.of("docs/architecture.md")));
        assertTrue(Files.exists(Path.of("src/main/resources/templates/request-demo.html")));
        assertTrue(Files.exists(Path.of("src/main/resources/templates/student-scenario.html")));
        assertTrue(Files.exists(Path.of("src/main/java/edu/campus/request/domain/ServiceRequest.java")));
        assertTrue(Files.exists(Path.of("src/main/java/edu/campus/request/domain/ApplicationStatus.java")));
    }

    @Test
    void keyControllersExist() {
        assertTrue(Files.exists(Path.of("src/main/java/edu/campus/request/interfaces/RequestPageController.java")));
        assertTrue(Files.exists(Path.of("src/main/java/edu/campus/announcement/interfaces/AnnouncementPageController.java")));
    }
}
