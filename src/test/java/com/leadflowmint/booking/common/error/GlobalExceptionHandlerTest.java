package com.leadflowmint.booking.common.error;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Proves every kind of error comes back in the right shape.
 * Runs without a database or a full app start, so it takes about a second.
 */
class GlobalExceptionHandlerTest {

    // A fake controller that exists only in this test, to trigger each kind of error.
    record Body(@NotBlank String name, @Email String email) {}

    @RestController
    static class TestController {
        @PostMapping("/test/validate")
        String validate(@Valid @RequestBody Body body) { return "ok"; }

        @GetMapping("/test/conflict")
        String conflict() { throw new ApiException(HttpStatus.CONFLICT, "That time was just booked."); }

        @GetMapping("/test/missing")
        String missing() { throw new NotFoundException("No groomer called 'nope'."); }

        @GetMapping("/test/crash")
        String crash() { throw new IllegalStateException("secret internal detail"); }
    }

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new TestController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void invalidBodyReturns400AndNamesTheBadFields() throws Exception {
        mvc.perform(post("/test/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("name")))
                .andExpect(content().string(containsString("email")));
    }

    @Test
    void apiExceptionKeepsItsStatusAndMessage() throws Exception {
        mvc.perform(get("/test/conflict"))
                .andExpect(status().isConflict())
                .andExpect(content().string(containsString("That time was just booked.")));
    }

    @Test
    void notFoundReturns404() throws Exception {
        mvc.perform(get("/test/missing"))
                .andExpect(status().isNotFound());
    }

    @Test
    void unexpectedErrorReturns500WithoutLeakingDetails() throws Exception {
        mvc.perform(get("/test/crash"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(not(containsString("secret internal detail"))));
    }
}
