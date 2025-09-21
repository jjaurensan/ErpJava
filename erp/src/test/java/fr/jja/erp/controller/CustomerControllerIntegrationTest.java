package fr.jja.erp.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetCustomersIsOk() throws Exception {
        mockMvc.perform(get("/customers"))
               .andExpect(status().isOk());
    }

    @Test
    void testCreateCustomer() throws Exception {
        String json = """
            {
              "name": "Bob",
              "email": "bob@test.com"
            }
            """;

        mockMvc.perform(post("/customers")
                .contentType("application/json")
                .content(json))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.name").value("Bob"))
               .andExpect(jsonPath("$.email").value("bob@test.com"));
    }
}
