package com.example.aop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class AuditTrailTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void putUpdatesFilingAndRecordsBeforeAfterAuditEntry() throws Exception {
        mockMvc.perform(put("/api/tax-filings/TF-100")
                .header("X-Actor", "officer-lee")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"taxAmountCents": 145000, "status": "SUBMITTED"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.taxAmountCents").value(145000))
            .andExpect(jsonPath("$.status").value("SUBMITTED"));

        mockMvc.perform(get("/api/tax-filings/audit-logs"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].actor").value("officer-lee"))
            .andExpect(jsonPath("$[0].beforeValue.taxAmountCents").value(120000))
            .andExpect(jsonPath("$[0].afterValue.taxAmountCents").value(145000))
            .andExpect(jsonPath("$[0].sha256Proof").isNotEmpty());
    }
}