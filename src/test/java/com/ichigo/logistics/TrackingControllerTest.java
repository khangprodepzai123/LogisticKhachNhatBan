package com.ichigo.logistics;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Integration tests verifying the simple shipment tracking module.
 */
@SpringBootTest
@AutoConfigureMockMvc
class TrackingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void trackingPageRendersSearchAndSampleNumbers() throws Exception {
        mockMvc.perform(get("/tracking"))
                .andExpect(status().isOk())
                .andExpect(view().name("tracking"))
                .andExpect(content().string(containsString("お荷物・配送状況の追跡")))
                .andExpect(content().string(containsString("ICH-2026-0001")));
    }

    @Test
    void trackingLookupFindsShipmentIgnoringCase() throws Exception {
        mockMvc.perform(get("/tracking").param("number", "ich-2026-0001"))
                .andExpect(status().isOk())
                .andExpect(view().name("tracking"))
                .andExpect(content().string(containsString("配達完了")))
                .andExpect(content().string(containsString("品川ロジスティクスセンター")));
    }

    @Test
    void trackingLookupShowsMessageWhenNotFound() throws Exception {
        mockMvc.perform(get("/tracking").param("number", "UNKNOWN-999"))
                .andExpect(status().isOk())
                .andExpect(view().name("tracking"))
                .andExpect(content().string(containsString("該当するお荷物が見つかりませんでした")));
    }
}
