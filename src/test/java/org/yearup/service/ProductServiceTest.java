package org.yearup.service;

// JUnit testing annotations
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

// Mockito testing tools
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

// Product model and repository
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

// Assertion and mocking methods
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Enables Mockito
class ProductServiceTest
{
    @Mock // Creates a fake repository
    private ProductRepository productRepository;

    @InjectMocks // Injects the mock into the service
    private ProductService productService;
}