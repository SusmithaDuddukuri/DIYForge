
package com.diyforge.service;

import com.diyforge.model.Material;
import com.diyforge.model.Project;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DataServiceTest {

    private DataService dataService;

    @BeforeEach
    void setUp() {
        dataService = new DataService();
        dataService.seed();
    }

    @Test
    void shouldSeedAllApplicationData() {
        assertEquals(80, dataService.getAllProjects().size());
        assertEquals(24, dataService.getAllTools().size());
        assertEquals(23, dataService.getAllMaterials().size());
        assertEquals(25, dataService.getAllWorkshops().size());
        assertEquals(40, dataService.getAllMembers().size());
    }

    @Test
    void shouldFindExistingProject() {
        assertTrue(dataService.getProject("PRJ0001").isPresent());
    }

    @Test
    void shouldReturnEmptyForMissingProject() {
        assertTrue(dataService.getProject("UNKNOWN").isEmpty());
    }

    @Test
    void shouldSaveNewProject() {
        Project project = new Project(
                null,
                "Test Workshop Project",
                "Woodworking",
                "Planning",
                "Beginner",
                "Test Owner",
                LocalDate.now(),
                LocalDate.now().plusDays(30),
                0,
                1500,
                0,
                "Unit test project"
        );

        Project saved = dataService.saveProject(project);

        assertNotNull(saved.getId());
        assertTrue(dataService.getProject(saved.getId()).isPresent());
        assertEquals("Test Workshop Project", saved.getName());
    }

    @Test
    void shouldDeleteExistingProject() {
        assertTrue(dataService.deleteProject("PRJ0001"));
        assertFalse(dataService.getProject("PRJ0001").isPresent());
    }

    @Test
    void shouldUpdateToolStatus() {
        var updated = dataService.updateToolStatus("TOL001", "Maintenance");

        assertNotNull(updated);
        assertEquals("Maintenance", updated.getStatus());
    }

    @Test
    void shouldRestockMaterial() {
        Material material = dataService.getAllMaterials().get(0);
        String id = material.getId();
        int previousStock = material.getStock();

        Material updated = dataService.restockMaterial(id, 20);

        assertNotNull(updated);
        assertEquals(previousStock + 20, updated.getStock());
        assertEquals("In Stock", updated.getStatus());
    }

    @Test
    void shouldReturnDashboardStatistics() {
        Map<String, Object> stats = dataService.getDashboardStats();

        assertEquals(80, stats.get("totalProjects"));
        assertEquals(24, stats.get("totalTools"));
        assertEquals(23, stats.get("totalMaterials"));
        assertEquals(40, stats.get("totalMembers"));
        assertNotNull(stats.get("projectsByCategory"));
        assertNotNull(stats.get("projectsByStatus"));
    }
}
