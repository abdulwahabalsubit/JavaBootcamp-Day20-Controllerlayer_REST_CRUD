package org.example.bankmanagementsystem.Controller;

import org.example.bankmanagementsystem.Api.ApiResponse;
import org.example.bankmanagementsystem.Model.Bank;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank")
public class BankController {
    // http://localhost:7003/api/v1/bank/addcustomer
    ArrayList<Bank> customers = new ArrayList<>();

    @GetMapping("/displayallcustomers")
    public ArrayList<Bank> displayAllCustomers() {
        return customers;
    }

    @PostMapping("/addcustomer")
    public ApiResponse addCustomer(@RequestBody Bank user) {
        Bank newUser = new Bank(user.getId(), user.getUserName(), user.getBalance());
        customers.add(newUser);
//        for (int i = 1; i < 11; i++) {
//            customers.add(new Bank(user.getId() + i, user.getUserName() + i, (1000.5 + i)));
//        }
        return new ApiResponse("customer added successfully");
    }

    @PutMapping("/updatecustomer/{id}")
    public ApiResponse updateCustomerById(@RequestBody Bank customer, @PathVariable String id) {
        for (Bank user : customers) {
            if (user.getId().equalsIgnoreCase(id)) {
                user.setBalance(customer.getBalance());
                user.setUserName(customer.getUserName());
                return new ApiResponse("customer added successfully");
            }
        }
        return new ApiResponse(id + ": customer id not exist!!!");
    }

    @DeleteMapping("/deletecustomer/{id}")
    public ApiResponse deleteCustomerById(@PathVariable String id) {
        for (Bank customer : customers) {
            if (customer.getId().equalsIgnoreCase(id)) {
                customers.remove(customer);
                return new ApiResponse(id + ": customer deleted successfully");
            }
        }
        return new ApiResponse(id + ": customer id not exist!!!");
    }

    @PutMapping("/deposit/{id}")
    public ApiResponse depositToCustomerById(@RequestBody Bank customer, @PathVariable String id) {

        if (customer.getBalance() <= 0)
            return new ApiResponse(customer.getBalance() + ": the mount must by grater than 0");

        for (Bank user : customers) {
            if (user.getId().equalsIgnoreCase(id)) {
                user.setBalance(user.getBalance() + customer.getBalance());
                return new ApiResponse("balance changed successfully for customer id: " + id + " and your new balance is: " + user.getBalance());
            }
        }
        return new ApiResponse(id + ": customer id not exist!!!");
    }

    @PutMapping("/withdraw/{id}")
    public ApiResponse withdrawFromCustomerById(@RequestBody Bank customer, @PathVariable String id) {
        if (customer.getBalance() <= 0)
            return new ApiResponse(customer.getBalance() + ": the mount must by grater than 0");

        for (Bank user : customers) {
            if (user.getId().equalsIgnoreCase(id)) {
                if (user.getBalance() <= 0)
                    return new ApiResponse(customer.getBalance() + ": your balance must by grater than 0");
                user.setBalance(user.getBalance() - customer.getBalance());
                return new ApiResponse("balance changed successfully for customer id: " + id + " and your new balance is: " + user.getBalance());
            }
        }
        return new ApiResponse(id + ": customer id not exist!!!");
    }


}
