package com.businessmodel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;
import com.businessmodel.dto.AmountDto;
import com.businessmodel.dto.CustomerDto;
import com.businessmodel.dto.OrderDetailDto;
import com.businessmodel.dto.OrderWithDetailsDto;
import com.businessmodel.dto.ProductDto;
import com.businessmodel.entity.Employee;
import com.businessmodel.entity.Office;
import com.businessmodel.entity.Order;
import com.businessmodel.entity.OrderDetail;
import com.businessmodel.entity.OrderDetailId;
import com.businessmodel.entity.Product;
import com.businessmodel.entity.ProductLine;
import com.businessmodel.repository.CustomerRepo;
import com.businessmodel.repository.EmployeeRepo;
import com.businessmodel.repository.OfficeRepo;
import com.businessmodel.repository.OrderDetailRepo;
import com.businessmodel.repository.OrderRepo;
import com.businessmodel.repository.ProductLineRepo;
import com.businessmodel.repository.ProductRepo;
import com.businessmodel.service.CustomerService;
import com.businessmodel.service.OrderService;
import com.businessmodel.service.PaymentService;
import com.businessmodel.service.ProductService;
import java.util.UUID;
@SpringBootTest
@Transactional
@Rollback(true)
public class DataInsertAllTablesTest {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private ProductService productService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private ProductLineRepo productLineRepo;
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private OrderDetailRepo orderDetailRepo;
    @Autowired
    private OfficeRepo officeRepo;
    @Autowired
    private EmployeeRepo employeeRepo;
    @Test
    void insertAllData() {
        System.out.println("Starting data insertion...");
        Office office = new Office();
        office.setOfficeCode("1");
        office.setCity("Chennai");
        office.setPhone("044-1234567");
        office.setAddressLine1("123 Business Road");
        office.setCountry("India");
        office.setPostalCode("600001");
        office.setTerritory("Asia");
        officeRepo.save(office);
        Employee manager = new Employee();
        manager.setEmployeeNumber(1001);
        manager.setFirstName("Amit");
        manager.setLastName("Sharma");
        manager.setExtension("x101");
        manager.setEmail("amit.sharma@example.com");
        manager.setJobTitle("Sales Manager");
        manager.setOffice(office);
        employeeRepo.save(manager);
        int customerNumber = uniqueCustomerNumber();
        CustomerDto customerDto = new CustomerDto();
        customerDto.setCustomerNumber(customerNumber);
        customerDto.setCustomerName("Tamil Traders " + customerNumber);
        customerDto.setContactFirstName("Suresh");
        customerDto.setContactLastName("Kumar");
        customerDto.setPhone("9840012345");
        customerDto.setAddressLine1("12 Race Course");
        customerDto.setCity("Chennai");
        customerDto.setState("TN");
        customerDto.setPostalCode("600001");
        customerDto.setCountry("India");
        customerDto.setCreditLimit(new BigDecimal("25000"));
        CustomerDto savedCustomer = customerService.createCustomer(customerDto);
        ProductLine productLine = new ProductLine();
        productLine.setProductLine("ClassicCars-" + System.currentTimeMillis());
        productLine.setTextDescription("Vintage and collectible vehicles");
        productLine.setHtmlDescription("<p>Classic cars and collectibles</p>");
        productLineRepo.save(productLine);
        String productCode = uniqueProductCode();
        ProductDto productDto = new ProductDto();
        productDto.setProductCode(productCode);
        productDto.setProductName("1969 Ford Mustang");
        productDto.setProductLine(productLine);
        productDto.setProductScale("1:18");
        productDto.setProductVendor("Autoart Studio Design");
        productDto.setQuantityInStock((short) 500);
        productDto.setBuyPrice(new BigDecimal("95.00"));
        productDto.setMsrp(new BigDecimal("150.00"));
        ProductDto savedProduct = productService.createProduct(productDto);
        int orderNumber = uniqueOrderNumber();
        OrderWithDetailsDto orderDto = new OrderWithDetailsDto();
        orderDto.setOrderNumber(orderNumber);
        orderDto.setOrderDate(LocalDate.now());
        orderDto.setStatus("In Process");
        orderDto.setCustomerName(savedCustomer.getCustomerName());
        orderDto.setOrderDetails(List.of(
                new OrderDetailDto(savedProduct.getProductCode(), savedProduct.getProductName(), 2, new BigDecimal("150.00"))
        ));
        OrderWithDetailsDto createdOrder = orderService.createOrder(orderDto);
        Order order = orderRepo.findById(createdOrder.getOrderNumber()).orElseThrow();
        Product product = productRepo.findById(savedProduct.getProductCode()).orElseThrow();
        OrderDetailId orderDetailId = new OrderDetailId(order.getOrderNumber(), product.getProductCode());
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setId(orderDetailId);
        orderDetail.setOrder(order);
        orderDetail.setProduct(product);
        orderDetail.setQuantityOrdered(2);
        orderDetail.setPriceEach(new BigDecimal("150.00"));
        orderDetail.setOrderLineNumber((short) 1);
        orderDetailRepo.save(orderDetail);
        AmountDto paymentDto = new AmountDto();
        paymentDto.setCustomerNumber(savedCustomer.getCustomerNumber());
        paymentDto.setCheckNumber("CHK-" + UUID.randomUUID());
        paymentDto.setPaymentDate(LocalDate.now());
        paymentDto.setAmount(new BigDecimal("300.00"));
        AmountDto savedPayment = paymentService.createPayment(paymentDto);
        System.out.println("Inserted Office: " + office.getOfficeCode());
        System.out.println("Inserted Employee: " + manager.getEmployeeNumber());
        System.out.println("Inserted Customer: " + savedCustomer.getCustomerNumber());
        System.out.println("Inserted Product Line: " + productLine.getProductLine());
        System.out.println("Inserted Product: " + savedProduct.getProductCode());
        System.out.println("Inserted Order: " + createdOrder.getOrderNumber());
        System.out.println("Inserted Order Detail for product: " + product.getProductCode());
        System.out.println("Inserted Payment: " + savedPayment.getCheckNumber());
        System.out.println("All data inserted successfully.");
    }
    private int uniqueCustomerNumber() {
        int base = 9000;
        int candidate = base + (int) (System.currentTimeMillis() % 900000);
        while (customerRepo.existsById(candidate)) {
            candidate = base + (int) (Math.random() * 900000);
        }
        return candidate;
    }
    private int uniqueOrderNumber() {
        return Math.abs(UUID.randomUUID().hashCode()) + 10000;
    }
    private String uniqueProductCode() {
        return "P" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
    }
}
