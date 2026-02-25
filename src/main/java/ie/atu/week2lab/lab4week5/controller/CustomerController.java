package ie.atu.week2lab.lab4week5.controller;

import ie.atu.week2lab.lab4week5.model.Customer;
import ie.atu.week2lab.lab4week5.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {this.customerService = customerService;}
    @PostMapping("/addCustomer")
    public ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer customer) {
        Customer saved = customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/allCustomers")
    public ResponseEntity<List<Customer>> getAllCustomers() {return ResponseEntity.ok(customerService.getAllCustomers());}
}