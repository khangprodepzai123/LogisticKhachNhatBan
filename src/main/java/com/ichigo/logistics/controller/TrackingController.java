package com.ichigo.logistics.controller;

import com.ichigo.logistics.model.Shipment;
import com.ichigo.logistics.service.TrackingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Handles shipment tracking lookup pages.
 */
@Controller
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @GetMapping("/tracking")
    public String tracking(
            @RequestParam(name = "number", required = false) String trackingNumber,
            Model model) {
        model.addAttribute("activePage", "tracking");
        model.addAttribute("sampleNumbers", trackingService.getSampleTrackingNumbers());

        String query = trackingNumber == null ? "" : trackingNumber.trim();
        model.addAttribute("query", query);

        if (!query.isEmpty()) {
            Optional<Shipment> shipment = trackingService.findByTrackingNumber(query);
            if (shipment.isPresent()) {
                model.addAttribute("shipment", shipment.get());
            } else {
                model.addAttribute("notFound", true);
            }
        }

        return "tracking";
    }
}
