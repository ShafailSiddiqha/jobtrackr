package com.shafail.jobtrackr.controller;

import com.shafail.jobtrackr.model.Resume;
import com.shafail.jobtrackr.repository.ResumeRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ResumeController {

    private final ResumeRepository repository;

    public ResumeController(ResumeRepository repository) {
        this.repository = repository;
    }

    // (OPTIONAL PAGE - can keep or remove)
    @GetMapping("/resumes")
    public String resumes(Model model) {
        model.addAttribute("resumes", repository.findAll());
        return "resumes";
    }

    // ✅ Upload Resume (NOW SHOWS ON DASHBOARD)
    @PostMapping("/upload-resume")
    public String uploadResume(@RequestParam("file") MultipartFile file,
                               @RequestParam("category") String category) throws IOException {

        Resume resume = new Resume();
        resume.setFileName(file.getOriginalFilename());
        resume.setCategory(category);
        resume.setData(file.getBytes());

        repository.save(resume); // ✅ FIXED

        return "redirect:/"; // dashboard
    }

    // ✅ Proper Download (VERY IMPORTANT)
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {

        Resume resume = repository.findById(id).orElseThrow();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resume.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(resume.getData());
    }

    // ✅ Delete (redirect to dashboard now)
    @GetMapping("/delete-resume/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/"; // dashboard
    }
}