package com.shafail.jobtrackr.controller;

import com.shafail.jobtrackr.model.Application;
import com.shafail.jobtrackr.repository.ApplicationRepository;
import com.shafail.jobtrackr.repository.ResumeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ApplicationController {

    private final ApplicationRepository repository;
    private final ResumeRepository resumeRepository;

    public ApplicationController(ApplicationRepository repository,
                                 ResumeRepository resumeRepository) {
        this.repository = repository;
        this.resumeRepository = resumeRepository;
    }

    // ================= DASHBOARD =================
    @GetMapping("/")
    public String dashboard(Model model) {

        List<Application> applications = repository.findAll();

        long applied = applications.stream()
                .filter(a -> "Applied".equalsIgnoreCase(a.getStatus()))
                .count();

        long shortlisted = applications.stream()
                .filter(a -> "Shortlisted".equalsIgnoreCase(a.getStatus()))
                .count();

        long interview = applications.stream()
                .filter(a -> "Interview".equalsIgnoreCase(a.getStatus()))
                .count();

        long offer = applications.stream()
                .filter(a -> "Offer".equalsIgnoreCase(a.getStatus()))
                .count();

        long rejected = applications.stream()
                .filter(a -> "Rejected".equalsIgnoreCase(a.getStatus()))
                .count();

        model.addAttribute("total", applications.size());
        model.addAttribute("applied", applied);
        model.addAttribute("shortlisted", shortlisted);
        model.addAttribute("interview", interview);
        model.addAttribute("offer", offer);
        model.addAttribute("rejected", rejected);

        // Resume list
        model.addAttribute("resumes", resumeRepository.findAll());

        return "dashboard";
    }

    // ================= APPLICATION LIST =================
    @GetMapping("/applications")
    public String applications(Model model) {

        model.addAttribute("applications",
                repository.findAllByOrderByCompanyNameAsc());

        return "applications";
    }

    // ================= ADD PAGE =================
    @GetMapping("/add")
    public String addPage(Model model) {

        model.addAttribute("application", new Application());

        return "add-application";
    }

    // ================= EDIT =================
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Application app = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        model.addAttribute("application", app);

        return "add-application";
    }

    // ================= SAVE =================
    @PostMapping("/save")
    public String save(@ModelAttribute Application application) {

        repository.save(application);
        return "redirect:/applications";
    }

    // ================= DELETE =================
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        repository.deleteById(id);
        return "redirect:/applications";
    }

    // ================= STATUS UPDATE =================
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam Long id,
                               @RequestParam String status) {

        Application app = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);
        repository.save(app);

        return "redirect:/applications";
    }
}