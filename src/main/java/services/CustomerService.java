package services;

import com.klu.model.Customer;
import com.klu.repository.CustomerRepository;

import org.springframework.http.codec.CodecConfigurer.CustomCodecs;
import org.springframework.stereotype.Service;

import java.util.List;

import javax.management.loading.ClassLoaderRepository;

@Service
public class CustomerService {

    private final ClassLoaderRepository customerRepository;

    public CustomerService(ClassLoaderRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // CREATE
    public Customer addCustomer(CustomCodecs customer) {
        return customerRepository.save(customer);
    }

    // READ ALL
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // READ BY ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = customerRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(customer.getName());
            existing.setEmail(customer.getEmail());
            return customerRepository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
