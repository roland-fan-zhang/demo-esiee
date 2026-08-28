package fr.uge.esiee.demo.customer;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private CustomerService service;

  private static Customer sampleCustomer() {
    return new Customer("10000000001", "Martin", "Claire", LocalDate.of(1988, 3, 14),
        new BigDecimal("3200.00"), new BigDecimal("400.00"), new BigDecimal("8500.00"), false);
  }

  @Test
  void returns200AndTheCustomerWhenItExists() throws Exception {
    when(service.getCustomer("10000000001")).thenReturn(Optional.of(sampleCustomer()));

    mockMvc.perform(get("/customers/{id}", "10000000001"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value("10000000001"))
        .andExpect(jsonPath("$.lastName").value("Martin"))
        .andExpect(jsonPath("$.firstName").value("Claire"))
        .andExpect(jsonPath("$.birthDate").value("1988-03-14"))
        .andExpect(jsonPath("$.monthlyIncome").value(3200.00))
        .andExpect(jsonPath("$.monthlyDebtPayments").value(400.00))
        .andExpect(jsonPath("$.outstandingDebt").value(8500.00))
        .andExpect(jsonPath("$.creditIncidentRegistered").value(false))
        .andExpect(jsonPath("$.debtRatio").value(0.1250));
  }

  @Test
  void omitsTheDebtRatioWhenItCannotBeComputed() throws Exception {
    var customer = new Customer("10000000008", "Petit", "Laura", LocalDate.of(1986, 7, 21),
        null, null, null, false);
    when(service.getCustomer("10000000008")).thenReturn(Optional.of(customer));

    mockMvc.perform(get("/customers/{id}", "10000000008"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.debtRatio").doesNotExist());
  }

  @Test
  void returns404WhenTheCustomerIsUnknown() throws Exception {
    when(service.getCustomer("99999999999")).thenReturn(Optional.empty());

    mockMvc.perform(get("/customers/{id}", "99999999999"))
        .andExpect(status().isNotFound());
  }

  @Test
  void returns400WhenTheIdIsTooShort() throws Exception {
    mockMvc.perform(get("/customers/{id}", "1234"))
        .andExpect(status().isBadRequest());

    verify(service, never()).getCustomer(any());
  }

  @Test
  void returns400WhenTheIdIsNotNumeric() throws Exception {
    mockMvc.perform(get("/customers/{id}", "1000000000A"))
        .andExpect(status().isBadRequest());

    verify(service, never()).getCustomer(any());
  }
}
