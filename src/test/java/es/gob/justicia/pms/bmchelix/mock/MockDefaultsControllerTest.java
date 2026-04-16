package es.gob.justicia.pms.bmchelix.mock;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MockDefaultsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldExposeDefaultChangeAndProblemOperations() throws Exception {
        mockMvc.perform(get("/api/v2/change/CRQ000000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("CRQ000000000001"))
                .andExpect(jsonPath("$.status").value("Draft"));

        mockMvc.perform(get("/api/v2/problem/PBI000000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("PBI000000000001"))
                .andExpect(jsonPath("$.status").value("Assigned"));
    }

    @Test
    void shouldExposeMissingSwaggerOperations() throws Exception {
        mockMvc.perform(get("/api/attachment/download/HPD:WorkLog/1000000351/AGGADGGXJ6E3GAQX5FEYQX5FEY55OK"))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_DISPOSITION, containsString("mock-attachment.txt")))
                .andExpect(content().contentType(MediaType.APPLICATION_OCTET_STREAM));

        mockMvc.perform(get("/api/v2/api/schemaReport"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(true));

        mockMvc.perform(get("/api/v2/api/validate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(true));

        mockMvc.perform(post("/api/v2/foundation/supportGroups")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("SGP000000000001"));

        mockMvc.perform(get("/api/v2/person/usuario.justicia"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loginId").value("usuario.justicia"))
                .andExpect(jsonPath("$.assigneeSupportGroups[0].name").value("Soporte Justicia"));

        mockMvc.perform(get("/api/v2/person/permission"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.permission[0]").value("Incident Master"));

        mockMvc.perform(get("/api/v2/incident/INC123/recommended/knowledge"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("knowledge"));

        mockMvc.perform(get("/api/v2/problem/PBI123/recommended/knowledge"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("knowledge"));

        mockMvc.perform(post("/api/v2/worknote/incident/INC123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("WN-CREATED"));
    }

    @Test
    void shouldPreferExactDefaultsOverTemplateFallbacks() throws Exception {
        mockMvc.perform(get("/api/v2/incident/INC000000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("INC000000000001"))
                .andExpect(jsonPath("$.summary").value("Incidencia mock"));

        mockMvc.perform(get("/api/v2/incident/INC999000999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("INC-TEMPLATE"))
                .andExpect(jsonPath("$.summary").value("Incidencia mock generica"));
    }

    @Test
    void shouldExposeGenericMetadataWorknoteAndPatchFallbacks() throws Exception {
        mockMvc.perform(get("/api/metadata/task"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.workNote.types[0].value").value("General Information"));

        mockMvc.perform(get("/api/v2/worknote/task/TASK123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("WN-TEMPLATE"));

        mockMvc.perform(patch("/api/v2/change/CRQ123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Implementation In Progress"));
    }
}
