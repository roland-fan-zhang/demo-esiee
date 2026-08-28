package fr.uge.esiee.demo.customer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

  @Mock
  private CustomerRepository repository;

  @InjectMocks
  private CustomerService service;

  private static Customer sampleCustomer() {
    return new Customer("10000000001", "Martin", "Claire", LocalDate.of(1988, 3, 14),
        new BigDecimal("3200.00"), new BigDecimal("400.00"), new BigDecimal("8500.00"), false);
  }

  @Test
  void returnsTheCustomerFoundByTheRepository() {
    var expected = sampleCustomer();
    when(repository.findById("10000000001")).thenReturn(Optional.of(expected));

    var result = service.getCustomer("10000000001");

    assertTrue(result.isPresent());
    assertSame(expected, result.orElseThrow());
  }

  @Test
  void returnsAnEmptyOptionalForAnUnknownCustomer() {
    when(repository.findById("99999999999")).thenReturn(Optional.empty());

    var result = service.getCustomer("99999999999");

    assertEquals(Optional.empty(), result);
  }

  @Test
  void passesTheIdToTheRepositoryUnchanged() {
    when(repository.findById(any())).thenReturn(Optional.empty());

    service.getCustomer("10000000002");

    var idCaptor = ArgumentCaptor.forClass(String.class);
    verify(repository).findById(idCaptor.capture());
    assertEquals("10000000002", idCaptor.getValue());
    verifyNoMoreInteractions(repository);
  }
}
