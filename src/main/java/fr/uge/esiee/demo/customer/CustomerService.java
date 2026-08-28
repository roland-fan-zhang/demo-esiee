package fr.uge.esiee.demo.customer;

import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

  private final CustomerRepository repository;

  public CustomerService(CustomerRepository repository) {
    this.repository = repository;
  }

  public Optional<Customer> getCustomer(String id) {
    return repository.findById(id);
  }

}