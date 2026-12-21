package com.example.customerapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerApiApplicationTests {
    private final MockMvc mockMvc;

    @Autowired
    CustomerApiApplicationTests(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void customerCanBeCreatedReadUpdatedAndDeleted() throws Exception {
        String newCustomer = "{\"name\":\"Sam Lee\",\"email\":\"sam@example.com\"}";
        String changedCustomer = "{\"name\":\"Sam Updated\",\"email\":\"sam.updated@example.com\"}";

        mockMvc.perform(post("/customers")
                        .contentType("application/json")
                        .content(newCustomer))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sam Lee"));

        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("sam@example.com"));

        mockMvc.perform(put("/customers/1")
                        .contentType("application/json")
                        .content(changedCustomer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Sam Updated"));

        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("sam.updated@example.com"));

        mockMvc.perform(delete("/customers/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void missingCustomerReturnsNotFound() throws Exception {
        mockMvc.perform(get("/customers/99"))
                .andExpect(status().isNotFound());

        mockMvc.perform(put("/customers/99")
                        .contentType("application/json")
                        .content("{\"name\":\"Sam Lee\",\"email\":\"sam@example.com\"}"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/customers/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void invalidCustomerReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/customers")
                        .contentType("application/json")
                        .content("{\"name\":\"  \",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void openApiDocumentListsCustomerEndpoints() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("/customers")));
    }
}
