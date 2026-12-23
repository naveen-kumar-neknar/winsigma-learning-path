package com.example.customerapi;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import java.util.UUID;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@SpringBootTest
@AutoConfigureMockMvc
class CustomerApiApplicationTests {
    private final MockMvc mockMvc;
    @Autowired
    CustomerApiApplicationTests(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }
    @Test
    void createGetUpdateSearchAndDeleteCustomer() throws Exception {
        long customerId = createCustomer("Sam Lee", "sam@example.com");
        mockMvc.perform(get("/customers/" + customerId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Sam Lee"))
                .andExpect(jsonPath("$.message").value("Success"));
        mockMvc.perform(put("/customers/" + customerId)
                        .contentType("application/json")
                        .content("{\"name\":\"Sam Updated\",\"email\":\"sam.updated@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Sam Updated"));
        mockMvc.perform(get("/customers").param("email", "sam.updated@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].email").value("sam.updated@example.com"));
        mockMvc.perform(delete("/customers/" + customerId))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/customers/" + customerId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Customer with id " + customerId + " was not found"));
    }
    @Test
    void missingCustomerReturnsNotFoundForReadUpdateAndDelete() throws Exception {
        long missingId = 9_999_999L;
        mockMvc.perform(get("/customers/" + missingId))
                .andExpect(status().isNotFound());
        mockMvc.perform(put("/customers/" + missingId)
                        .contentType("application/json")
                        .content("{\"name\":\"Sam Lee\",\"email\":\"sam@example.com\"}"))
                .andExpect(status().isNotFound());
        mockMvc.perform(delete("/customers/" + missingId))
                .andExpect(status().isNotFound());
    }
    @Test
    void invalidCustomerInputReturnsValidationDetails() throws Exception {
        mockMvc.perform(post("/customers")
                        .contentType("application/json")
                        .content("{\"name\":\"  \",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.data").doesNotExist())
                .andExpect(jsonPath("$.message", containsString("name: Name is required")))
                .andExpect(jsonPath("$.message", containsString(
                        "email: Email should look like an email address")));
    }
    @Test
    void malformedJsonAndInvalidPathParameterReturnStandardErrors() throws Exception {
        mockMvc.perform(post("/customers")
                        .contentType("application/json")
                        .content("{invalid-json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                        .value("Request contains invalid JSON or parameter values"));
        mockMvc.perform(get("/customers/not-a-number"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                        .value("Request contains invalid JSON or parameter values"));
    }
    @Test
    void searchIsCaseInsensitiveAndPaginationUsesZeroBasedPages() throws Exception {
        String searchToken = "page" + UUID.randomUUID().toString().replace("-", "");
        createCustomer("Alex " + searchToken + " Green",
                "alex.one." + searchToken + "@example.com");
        createCustomer("Alex " + searchToken + " Blue",
                "alex.two." + searchToken + "@example.com");
        createCustomer("Casey " + searchToken + " Gray",
                "casey." + searchToken + "@example.com");
        mockMvc.perform(get("/customers")
                        .param("name", searchToken.toUpperCase())
                        .param("page", "1")
                        .param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].name").value("Alex " + searchToken + " Blue"));
        mockMvc.perform(get("/customers").param("email", "casey." + searchToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].name").value("Casey " + searchToken + " Gray"));
    }
    @Test
    void invalidPageValuesReturnBadRequest() throws Exception {
        mockMvc.perform(get("/customers").param("page", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("page cannot be less than 0"));
        mockMvc.perform(get("/customers").param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("size must be from 1 to 100"));
        mockMvc.perform(get("/customers").param("size", "101"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("size must be from 1 to 100"));
    }
    private long createCustomer(String name, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/customers")
                        .contentType("application/json")
                        .content("{\"name\":\"" + name + "\",\"email\":\"" + email + "\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").isNumber())
                .andReturn();
        Number customerId = JsonPath.read(result.getResponse().getContentAsString(), "$.data.id");
        return customerId.longValue();
    }
}
