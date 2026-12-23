package com.diyforge.controller;

import com.diyforge.model.Project;
import com.diyforge.service.DataService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class PageController {

    private final DataService dataService;

    public PageController(DataService dataService) {
        this.dataService = dataService;
    }

    private boolean isLoggedIn(HttpSession session) {
        return Boolean.TRUE.equals(session.getAttribute("loggedIn"));
    }

    private String requireLogin(HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        return null;
    }

    @GetMapping({"/", "/login"})
    public String loginPage(HttpSession session) {
        if (isLoggedIn(session)) return "redirect:/dashboard";
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          RedirectAttributes ra) {
        if (("admin".equals(username) && "admin123".equals(password)) ||
            ("maker".equals(username) && "maker123".equals(password))) {
            session.setAttribute("loggedIn", true);
            session.setAttribute("username", username);
            session.setAttribute("role", "admin".equals(username) ? "Admin" : "Maker");
            return "redirect:/dashboard";
        }
        ra.addFlashAttribute("error", "Invalid username or password");
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;
        model.addAttribute("stats", dataService.getDashboardStats());
        model.addAttribute("recentProjects", dataService.getAllProjects().stream().limit(6).collect(Collectors.toList()));
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "dashboard");
        return "dashboard";
    }

    @GetMapping("/projects")
    public String projects(@RequestParam(required = false) String q,
                           @RequestParam(required = false) String status,
                           HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;

        List<Project> list = dataService.getAllProjects();
        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                .filter(p -> p.getName().toLowerCase().contains(query)
                    || p.getId().toLowerCase().contains(query)
                    || (p.getOwner() != null && p.getOwner().toLowerCase().contains(query))
                    || (p.getCategory() != null && p.getCategory().toLowerCase().contains(query)))
                .collect(Collectors.toList());
        }
        if (status != null && !status.isBlank()) {
            list = list.stream().filter(p -> status.equals(p.getStatus())).collect(Collectors.toList());
        }

        model.addAttribute("projects", list);
        model.addAttribute("q", q);
        model.addAttribute("status", status);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "projects");
        return "projects";
    }

    @PostMapping("/projects/save")
    public String saveProject(@RequestParam(required = false) String id,
                              @RequestParam String name,
                              @RequestParam String category,
                              @RequestParam String difficulty,
                              @RequestParam String owner,
                              @RequestParam String status,
                              @RequestParam(defaultValue = "0") int progress,
                              @RequestParam(defaultValue = "0") double budget,
                              HttpSession session,
                              RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/login";

        Project p;
        if (id != null && !id.isBlank()) {
            p = dataService.getProject(id).orElse(new Project());
            p.setId(id);
        } else {
            p = new Project();
            p.setStartDate(LocalDate.now());
            p.setDueDate(LocalDate.now().plusDays(30));
            p.setMaterialsCost(0);
        }
        p.setName(name);
        p.setCategory(category);
        p.setDifficulty(difficulty);
        p.setOwner(owner == null || owner.isBlank() ? "Unknown" : owner);
        p.setStatus(status);
        p.setProgress(Math.max(0, Math.min(100, progress)));
        p.setBudget(budget);
        dataService.saveProject(p);
        ra.addFlashAttribute("success", id != null && !id.isBlank() ? "Project updated" : "Project created");
        return "redirect:/projects";
    }

    @PostMapping("/projects/delete/{id}")
    public String deleteProject(@PathVariable String id, HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/login";
        dataService.deleteProject(id);
        ra.addFlashAttribute("success", "Project deleted");
        return "redirect:/projects";
    }

    @GetMapping("/tools")
    public String tools(@RequestParam(required = false) String q,
                        @RequestParam(required = false) String status,
                        HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;

        var list = dataService.getAllTools();
        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                .filter(t -> t.getName().toLowerCase().contains(query)
                    || t.getId().toLowerCase().contains(query)
                    || t.getCategory().toLowerCase().contains(query))
                .collect(Collectors.toList());
        }
        if (status != null && !status.isBlank()) {
            list = list.stream().filter(t -> status.equals(t.getStatus())).collect(Collectors.toList());
        }

        model.addAttribute("tools", list);
        model.addAttribute("q", q);
        model.addAttribute("status", status);
        model.addAttribute("availableCount", dataService.getAllTools().stream().filter(t -> "Available".equals(t.getStatus())).count());
        model.addAttribute("inUseCount", dataService.getAllTools().stream().filter(t -> !"Available".equals(t.getStatus())).count());
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "tools");
        return "tools";
    }

    @PostMapping("/tools/status")
    public String updateToolStatus(@RequestParam String id, @RequestParam String status,
                                   HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/login";
        dataService.updateToolStatus(id, status);
        ra.addFlashAttribute("success", "Tool status updated");
        return "redirect:/tools";
    }

    @GetMapping("/materials")
    public String materials(@RequestParam(required = false) String q,
                            @RequestParam(required = false) String status,
                            HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;

        var list = dataService.getAllMaterials();
        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                .filter(m -> m.getName().toLowerCase().contains(query) || m.getId().toLowerCase().contains(query))
                .collect(Collectors.toList());
        }
        if (status != null && !status.isBlank()) {
            list = list.stream().filter(m -> status.equals(m.getStatus())).collect(Collectors.toList());
        }

        double totalValue = dataService.getAllMaterials().stream()
            .mapToDouble(m -> m.getStock() * m.getPrice()).sum();

        model.addAttribute("materials", list);
        model.addAttribute("q", q);
        model.addAttribute("status", status);
        model.addAttribute("lowStock", dataService.getAllMaterials().stream().filter(m -> "Low Stock".equals(m.getStatus())).count());
        model.addAttribute("outOfStock", dataService.getAllMaterials().stream().filter(m -> "Out of Stock".equals(m.getStatus())).count());
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "materials");
        return "materials";
    }

    @PostMapping("/materials/restock")
    public String restock(@RequestParam String id, HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/login";
        dataService.restockMaterial(id, 20);
        ra.addFlashAttribute("success", "Restocked +20 units");
        return "redirect:/materials";
    }

    @GetMapping("/workshops")
    public String workshops(@RequestParam(required = false) String q,
                            @RequestParam(required = false) String status,
                            HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;

        var list = dataService.getAllWorkshops();
        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                .filter(w -> w.getTitle().toLowerCase().contains(query)
                    || w.getInstructor().toLowerCase().contains(query))
                .collect(Collectors.toList());
        }
        if (status != null && !status.isBlank()) {
            list = list.stream().filter(w -> status.equals(w.getStatus())).collect(Collectors.toList());
        }

        model.addAttribute("workshops", list);
        model.addAttribute("q", q);
        model.addAttribute("status", status);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "workshops");
        return "workshops";
    }

    @GetMapping("/members")
    public String members(@RequestParam(required = false) String q,
                          @RequestParam(required = false) String role,
                          HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;

        var list = dataService.getAllMembers();
        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                .filter(m -> m.getName().toLowerCase().contains(query) || m.getId().toLowerCase().contains(query))
                .collect(Collectors.toList());
        }
        if (role != null && !role.isBlank()) {
            list = list.stream().filter(m -> role.equals(m.getRole())).collect(Collectors.toList());
        }

        model.addAttribute("members", list);
        model.addAttribute("q", q);
        model.addAttribute("roleFilter", role);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "members");
        return "members";
    }

    @GetMapping("/reports")
    public String reports(HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;
        model.addAttribute("stats", dataService.getDashboardStats());
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "reports");
        return "reports";
    }

    @GetMapping("/settings")
    public String settings(HttpSession session, Model model) {
        String redirect = requireLogin(session);
        if (redirect != null) return redirect;
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        model.addAttribute("activePage", "settings");
        return "settings";
    }
}
