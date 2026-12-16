package com.ichigo.logistics.controller;

import com.ichigo.logistics.model.CompanyMilestone;
import com.ichigo.logistics.service.CompanyProfileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Handles page requests for the Ichigo Logistics corporate introduction website.
 */
@Controller
public class CompanyController {

    private final CompanyProfileService companyProfileService;

    public CompanyController(CompanyProfileService companyProfileService) {
        this.companyProfileService = companyProfileService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<CompanyMilestone> milestones = companyProfileService.getHistoryMilestones();
        model.addAttribute("activePage", "home");
        model.addAttribute("companyNameJa", companyProfileService.getCompanyNameJa());
        model.addAttribute("companyNameEn", companyProfileService.getCompanyNameEn());
        model.addAttribute("metrics", companyProfileService.getKeyMetrics());
        model.addAttribute("services", companyProfileService.getCoreServices());
        model.addAttribute("recentMilestones", milestones.subList(Math.max(0, milestones.size() - 4), milestones.size()));
        model.addAttribute("overviewItems", companyProfileService.getCorporateOverview());
        model.addAttribute("offices", companyProfileService.getMajorOffices());
        return "index";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("activePage", "history");
        model.addAttribute("companyNameJa", companyProfileService.getCompanyNameJa());
        model.addAttribute("companyNameEn", companyProfileService.getCompanyNameEn());
        model.addAttribute("milestones", companyProfileService.getHistoryMilestones());
        return "history";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("activePage", "about");
        model.addAttribute("companyNameJa", companyProfileService.getCompanyNameJa());
        model.addAttribute("companyNameEn", companyProfileService.getCompanyNameEn());
        model.addAttribute("overviewItems", companyProfileService.getCorporateOverview());
        model.addAttribute("offices", companyProfileService.getMajorOffices());
        model.addAttribute("metrics", companyProfileService.getKeyMetrics());
        return "about";
    }
}
