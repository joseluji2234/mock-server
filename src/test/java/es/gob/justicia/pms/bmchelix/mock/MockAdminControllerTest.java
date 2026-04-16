package es.gob.justicia.pms.bmchelix.mock;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MockAdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldOverrideIncidentDetailResponse() throws Exception {
        mockMvc.perform(post("/__admin/mocks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "method": "GET",
                                  "path": "/api/v2/incident/INC999",
                                  "status": 200,
                                  "contentType": "application/json",
                                  "headers": {
                                    "X-Mock-Scenario": "postman-demo"
                                  },
                                  "body": {
                                    "id": "INC999",
                                    "summary": "Ticket configurado desde admin",
                                    "status": "Resolved"
                                  }
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.path").value("/api/v2/incident/INC999"));

        mockMvc.perform(get("/api/v2/incident/INC999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("INC999"))
                .andExpect(jsonPath("$.status").value("Resolved"));
    }

    @Test
    void shouldActivatePreparedScenario() throws Exception {
        mockMvc.perform(post("/__admin/mocks/scenarios/activate")
                        .param("code", "ticket-resolved"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activated").value(true));

        mockMvc.perform(get("/api/v2/incident/INC4000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Resolved"));
    }
}
