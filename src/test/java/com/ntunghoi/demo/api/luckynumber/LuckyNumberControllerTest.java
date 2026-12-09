package com.ntunghoi.demo.api.luckynumber;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import com.ntunghoi.demo.services.LuckyNumberService;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LuckyNumberController.class)
@Import(LuckyNumberService.class)
public class LuckyNumberControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @InjectMocks
  private LuckyNumberService luckyNumberService;

  @Test
  void shouldGenerateLuckyNumberWithDefaults() throws Exception {
    mockMvc.perform(get("/lucky-number"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.value").value(
            allOf(greaterThanOrEqualTo(1), lessThan(100))));
  }

  @ParameterizedTest(name = "Success: from {0} to {1}")
  @CsvSource({
      "10, 100",
      "30, 50",
      "20, 80"
  })
  void shouldGenerateLuckyNumberWithRange(int from, int to) throws Exception {
    mockMvc.perform(get("/lucky-number?from=%d&to=%d".formatted(from, to)))
        .andExpect(status().isOk())
        .andExpect((jsonPath("$.value").value(
            allOf(greaterThanOrEqualTo(from), lessThanOrEqualTo(to)))));
  }

  @ParameterizedTest(name = "Bad Request: from {0} to {1}")
  @CsvSource({
      "10, 10",
      "10, 3",
      "-1, 100",
      "0, -1"
  })
  void shouldBadRequestFailure(int from, int to) throws Exception {
    mockMvc.perform(get("/lucky-number?from=%d&to=%d".formatted(from, to)))
        .andExpect(status().is(400));
  }
}
