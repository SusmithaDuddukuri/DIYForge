package com.diyforge.service;

import com.diyforge.model.*;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class DataService {

    private final Map<String, Project> projects = new ConcurrentHashMap<>();
    private final Map<String, Tool> tools = new ConcurrentHashMap<>();
    private final Map<String, Material> materials = new ConcurrentHashMap<>();
    private final Map<String, Workshop> workshops = new ConcurrentHashMap<>();
    private final Map<String, Member> members = new ConcurrentHashMap<>();

    private final AtomicInteger projectSeq = new AtomicInteger(200);
    private final AtomicInteger toolSeq = new AtomicInteger(50);
    private final AtomicInteger matSeq = new AtomicInteger(50);
    private final AtomicInteger wsSeq = new AtomicInteger(50);
    private final AtomicInteger memberSeq = new AtomicInteger(100);

    private final Random random = new Random(42);

    @PostConstruct
    public void seed() {
        seedProjects();
        seedTools();
        seedMaterials();
        seedWorkshops();
        seedMembers();
    }

    private void seedProjects() {
        String[] names = {
            "Wooden Bookshelf", "LED Desk Lamp", "Smart Plant Waterer", "Custom Keyboard Case",
            "Wall-mounted Tool Rack", "Arduino Weather Station", "Upcycled Pallet Table",
            "3D Printed Phone Stand", "Epoxy Resin River Table", "DIY CNC Router",
            "Solar Phone Charger", "Leather Wallet", "Concrete Planters", "Floating Shelves",
            "Raspberry Pi NAS", "Custom PC Build", "Wooden Cutting Board", "Macrame Wall Hanging",
            "Bike Repair Stand", "Smart Mirror", "Hydroponic Setup", "Acoustic Guitar Build",
            "Laser Cut Lamp Shade", "Home Automation Hub", "Skateboard Deck", "Metal Garden Gate"
        };
        String[] cats = {"Woodworking", "Electronics", "3D Printing", "Metalwork", "Crafts", "Home Improvement", "Gardening"};
        String[] statuses = {"Planning", "In Progress", "Completed", "On Hold"};
        String[] diffs = {"Beginner", "Intermediate", "Advanced"};
        String[] owners = {"Aarav Sharma", "Priya Patel", "Rohan Singh", "Ananya Gupta", "Vikram Reddy", "Sneha Nair", "Kabir Mehta", "Diya Joshi"};

        for (int i = 1; i <= 80; i++) {
            String id = String.format("PRJ%04d", i);
            LocalDate start = LocalDate.now().minusDays(random.nextInt(200));
            Project p = new Project(
                id,
                names[random.nextInt(names.length)] + (random.nextBoolean() ? " #" + i : ""),
                cats[random.nextInt(cats.length)],
                statuses[random.nextInt(statuses.length)],
                diffs[random.nextInt(diffs.length)],
                owners[random.nextInt(owners.length)],
                start,
                start.plusDays(30 + random.nextInt(90)),
                random.nextInt(101),
                new double[]{500, 1000, 2000, 3500, 5000, 8000, 12000}[random.nextInt(7)],
                200 + random.nextInt(5000),
                random.nextBoolean() ? "Personal build" : "Workshop project"
            );
            projects.put(id, p);
        }
    }

    private void seedTools() {
        String[][] toolData = {
            {"Cordless Drill", "Power Tools"}, {"Circular Saw", "Power Tools"}, {"Jigsaw", "Power Tools"},
            {"Orbital Sander", "Power Tools"}, {"Table Saw", "Power Tools"}, {"Router", "Power Tools"},
            {"3D Printer (Ender 3)", "CNC / Digital"}, {"3D Printer (Prusa)", "CNC / Digital"},
            {"Laser Cutter", "CNC / Digital"}, {"CNC Router", "CNC / Digital"},
            {"Soldering Station", "Electronics"}, {"Multimeter", "Electronics"}, {"Oscilloscope", "Electronics"},
            {"Angle Grinder", "Power Tools"}, {"Welding Machine", "Metalwork"},
            {"Bench Vise", "Hand Tools"}, {"Clamps Set", "Hand Tools"}, {"Chisel Set", "Hand Tools"},
            {"Digital Caliper", "Hand Tools"}, {"Heat Gun", "Power Tools"}, {"Air Compressor", "Power Tools"},
            {"Shop Vac", "Power Tools"}, {"Workbench", "Hand Tools"}, {"Miter Saw", "Power Tools"}
        };
        String[] locs = {"Workshop A", "Workshop B", "Tool Crib", "Electronics Lab"};
        String[] statuses = {"Available", "In Use", "Maintenance"};
        String[] conditions = {"Excellent", "Good", "Fair"};

        for (int i = 0; i < toolData.length; i++) {
            String id = String.format("TOL%03d", i + 1);
            tools.put(id, new Tool(
                id, toolData[i][0], toolData[i][1],
                statuses[random.nextInt(statuses.length)],
                1 + random.nextInt(5),
                locs[random.nextInt(locs.length)],
                LocalDate.now().minusDays(10 + random.nextInt(180)),
                conditions[random.nextInt(conditions.length)]
            ));
        }
    }

    private void seedMaterials() {
        String[][] matData = {
            {"Plywood 18mm", "Wood"}, {"MDF 12mm", "Wood"}, {"Pine Board", "Wood"},
            {"PLA Filament (Black)", "Plastic"}, {"PLA Filament (White)", "Plastic"}, {"PETG Filament", "Plastic"},
            {"Epoxy Kit", "Finishing"}, {"Wood Glue", "Consumables"}, {"Screws Mixed Box", "Hardware"},
            {"Arduino Uno", "Electronics"}, {"ESP32 Board", "Electronics"}, {"Raspberry Pi 4", "Electronics"},
            {"LED Strip 5m", "Electronics"}, {"Sandpaper Assortment", "Consumables"},
            {"Acrylic Sheet", "Plastic"}, {"Aluminum Extrusion", "Hardware"}, {"Steel Angle", "Hardware"},
            {"Varnish", "Finishing"}, {"Paint (White)", "Finishing"}, {"Jumper Wires", "Electronics"},
            {"Servo Motors", "Electronics"}, {"Heat Shrink Tubing", "Consumables"}, {"Solder Wire", "Consumables"}
        };
        String[] units = {"pcs", "sheet", "kg", "roll", "box", "bottle", "meter"};
        String[] suppliers = {"Local Hardware", "Amazon Business", "Maker Supply Co.", "Specialty Store"};

        for (int i = 0; i < matData.length; i++) {
            String id = String.format("MAT%03d", i + 1);
            int stock = random.nextInt(60);
            String status = stock == 0 ? "Out of Stock" : (stock < 10 ? "Low Stock" : "In Stock");
            materials.put(id, new Material(
                id, matData[i][0], matData[i][1], stock,
                units[random.nextInt(units.length)],
                50 + random.nextInt(2000),
                status, 10, suppliers[random.nextInt(suppliers.length)]
            ));
        }
    }

    private void seedWorkshops() {
        String[] titles = {
            "Intro to Woodworking", "3D Printing Basics", "Soldering 101", "Arduino Crash Course",
            "Laser Cutting Workshop", "Epoxy Resin Art", "Leather Crafting", "CNC for Beginners",
            "Home Automation with ESP32", "Furniture Restoration", "Advanced Joinery", "PCB Design Intro"
        };
        String[] instructors = {"Aarav Sharma", "Priya Patel", "Rohan Singh", "Ananya Gupta", "Vikram Reddy"};
        String[] locations = {"Workshop A", "Workshop B", "Electronics Lab", "Outdoor Area"};
        String[] statuses = {"Scheduled", "Ongoing", "Finished"};
        String[] times = {"10:00 AM", "2:00 PM", "5:00 PM", "11:00 AM"};
        String[] durations = {"2 hours", "3 hours", "Half day", "Full day"};

        for (int i = 1; i <= 25; i++) {
            String id = String.format("WS%03d", i);
            LocalDate date = LocalDate.now().plusDays(random.nextInt(60) - 15);
            int capacity = new int[]{8, 10, 12, 15, 20}[random.nextInt(5)];
            workshops.put(id, new Workshop(
                id, titles[random.nextInt(titles.length)], date,
                times[random.nextInt(times.length)], durations[random.nextInt(durations.length)],
                instructors[random.nextInt(instructors.length)],
                capacity, Math.min(capacity, 2 + random.nextInt(capacity)),
                statuses[random.nextInt(statuses.length)],
                new double[]{0, 299, 499, 799, 999}[random.nextInt(5)],
                locations[random.nextInt(locations.length)]
            ));
        }
    }

    private void seedMembers() {
        String[] first = {"Aarav", "Vivaan", "Aditya", "Ananya", "Diya", "Priya", "Rohan", "Kabir", "Sneha", "Vikram", "Meera", "Rahul"};
        String[] last = {"Sharma", "Patel", "Singh", "Gupta", "Reddy", "Nair", "Mehta", "Joshi", "Kumar", "Shah"};
        String[] roles = {"Maker", "Instructor", "Volunteer", "Admin"};
        String[] skillPool = {"Woodworking", "Electronics", "3D Printing", "Design", "Metalwork", "Coding", "Crafts"};

        for (int i = 1; i <= 40; i++) {
            String id = String.format("MBR%03d", i);
            List<String> skills = new ArrayList<>();
            int skillCount = 1 + random.nextInt(3);
            for (int s = 0; s < skillCount; s++) {
                String sk = skillPool[random.nextInt(skillPool.length)];
                if (!skills.contains(sk)) skills.add(sk);
            }
            members.put(id, new Member(
                id, first[random.nextInt(first.length)] + " " + last[random.nextInt(last.length)],
                roles[random.nextInt(roles.length)],
                LocalDate.now().minusDays(random.nextInt(400)),
                random.nextInt(12),
                random.nextDouble() > 0.15 ? "Active" : "Inactive",
                "maker" + i + "@diyforge.local",
                skills
            ));
        }
    }

    // ========== Projects ==========
    public List<Project> getAllProjects() {
        return new ArrayList<>(projects.values()).stream()
            .sorted(Comparator.comparing(Project::getStartDate).reversed())
            .collect(Collectors.toList());
    }

    public Optional<Project> getProject(String id) {
        return Optional.ofNullable(projects.get(id));
    }

    public Project saveProject(Project p) {
        if (p.getId() == null || p.getId().isBlank()) {
            p.setId(String.format("PRJ%04d", projectSeq.incrementAndGet()));
            if (p.getStartDate() == null) p.setStartDate(LocalDate.now());
        }
        projects.put(p.getId(), p);
        return p;
    }

    public boolean deleteProject(String id) {
        return projects.remove(id) != null;
    }

    // ========== Tools ==========
    public List<Tool> getAllTools() {
        return new ArrayList<>(tools.values());
    }

    public Optional<Tool> getTool(String id) {
        return Optional.ofNullable(tools.get(id));
    }

    public Tool updateToolStatus(String id, String status) {
        Tool t = tools.get(id);
        if (t != null) {
            t.setStatus(status);
        }
        return t;
    }

    // ========== Materials ==========
    public List<Material> getAllMaterials() {
        return new ArrayList<>(materials.values());
    }

    public Material restockMaterial(String id, int amount) {
        Material m = materials.get(id);
        if (m != null) {
            m.setStock(m.getStock() + amount);
            m.setStatus(m.getStock() == 0 ? "Out of Stock" : (m.getStock() < m.getReorderLevel() ? "Low Stock" : "In Stock"));
        }
        return m;
    }

    // ========== Workshops ==========
    public List<Workshop> getAllWorkshops() {
        return new ArrayList<>(workshops.values()).stream()
            .sorted(Comparator.comparing(Workshop::getDate))
            .collect(Collectors.toList());
    }

    // ========== Members ==========
    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    // ========== Stats ==========
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        long activeProjects = projects.values().stream()
            .filter(p -> "In Progress".equals(p.getStatus()) || "Planning".equals(p.getStatus())).count();
        long availableTools = tools.values().stream().filter(t -> "Available".equals(t.getStatus())).count();
        long upcomingWs = workshops.values().stream().filter(w -> "Scheduled".equals(w.getStatus())).count();
        long activeMembers = members.values().stream().filter(m -> "Active".equals(m.getStatus())).count();

        stats.put("activeProjects", activeProjects);
        stats.put("availableTools", availableTools);
        stats.put("upcomingWorkshops", upcomingWs);
        stats.put("activeMembers", activeMembers);
        stats.put("totalProjects", projects.size());
        stats.put("totalTools", tools.size());
        stats.put("totalMaterials", materials.size());
        stats.put("totalMembers", members.size());

        Map<String, Long> byCategory = projects.values().stream()
            .collect(Collectors.groupingBy(Project::getCategory, Collectors.counting()));
        stats.put("projectsByCategory", byCategory);

        Map<String, Long> byStatus = projects.values().stream()
            .collect(Collectors.groupingBy(Project::getStatus, Collectors.counting()));
        stats.put("projectsByStatus", byStatus);

        return stats;
    }
}
