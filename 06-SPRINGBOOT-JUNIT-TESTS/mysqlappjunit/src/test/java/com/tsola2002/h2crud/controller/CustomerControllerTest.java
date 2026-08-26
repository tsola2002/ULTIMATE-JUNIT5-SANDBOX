package com.tsola2002.h2crud.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tsola2002.h2crud.entity.Customer;
import com.tsola2002.h2crud.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @MockitoBean
    private CustomerService customerService;

    private Customer customer;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup(){

        

    }

    @Test
    void getAllCustomers() throws Exception {

        Customer customer1 = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        Customer customer2 = new Customer(
                2,
                "AY",
                "Surulere",
                "Male"
        );

        // EVENT WHEN GET ALL CUSTOMERS ENDPOINT IS BEING CALLED
        // IT SHOULD RETURN OBJECT ONE AND TWO
        when(customerService.getAllCustomers())
                .thenReturn(List.of(customer1, customer2));

        // PERFORM API REQUEST
        mockMvc.perform(
                get("/api/v1/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isOk())
                 .andExpect(jsonPath("$.size()").value(2))
                 .andExpect(jsonPath("$[0].name").value("Marcel"))
                 .andExpect(jsonPath("$[1].name").value("AY"));

                verify(customerService, times(1))
                        .getAllCustomers();
    }

    @Test
    void getCustomerById() throws Exception {

        Customer customer1 = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        // EVENT WHEN GET ONE CUSTOMERS RECORD ENDPOINT IS BEING CALLED
        // IT SHOULD RETURN ONLY ONE OBJECT
        when(customerService.getCustomerById(1))
                .thenReturn(customer1);

        mockMvc.perform(
                        get("/api/v1/customers/{id}", 1)
                                .contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Marcel"))
                .andExpect(jsonPath("$.gender").value("Male"))
                .andExpect(jsonPath("$.address").value("Lekki"));

        verify(customerService, times(1))
                .getCustomerById(1);

    }

    @Test
    void createCustomer() throws Exception {
        Customer customerRequest = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        Customer customerResponse = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        // EVENT WHEN GET ONE CUSTOMERS RECORD ENDPOINT IS BEING CALLED
        // IT SHOULD RETURN ONLY ONE OBJECT
        when(customerService.createCustomer(any(Customer.class)))
                .thenReturn(customerResponse);

        mockMvc.perform(
                        post("/api/v1/customers", 1)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(customerRequest))
                ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Marcel"))
                .andExpect(jsonPath("$.gender").value("Male"))
                .andExpect(jsonPath("$.address").value("Lekki"));

        verify(customerService, times(1))
                .createCustomer(any(Customer.class));


    }

    @Test
    void updateCustomer() throws Exception {

        Customer customerRequest = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        Customer customerResponse = new Customer(
                1,
                "Marcel",
                "Lekki",
                "Male"
        );

        // EVENT WHEN UPDATE CUSTOMER RECORD ENDPOINT IS BEING CALLED
        // IT SHOULD RETURN ONLY ONE OBJECT
        when(customerService.updateCustomer(
                eq(1),
                any(Customer.class)
                )).thenReturn(customerResponse);

        mockMvc.perform(
                        put("/api/v1/customers/{id}", 1)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(customerRequest))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Marcel"))
                .andExpect(jsonPath("$.gender").value("Male"))
                .andExpect(jsonPath("$.address").value("Lekki"));

        verify(customerService, times(1))
                .updateCustomer(eq(1), any(Customer.class));

    }

    @Test
    void deleteCustomer() throws Exception {
        doNothing()
                .when(customerService)
                .deleteCustomer(1);

        mockMvc.perform(
                delete("/api/v1/customers/{id}", 1)
        ).andExpect(status().isNoContent());

        verify(customerService, times(1))
                .deleteCustomer(1);
    }
}