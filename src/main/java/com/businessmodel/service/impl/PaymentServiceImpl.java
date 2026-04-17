package com.businessmodel.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.businessmodel.dto.AmountDto;
import com.businessmodel.entity.Customer;
import com.businessmodel.entity.Payment;
import com.businessmodel.entity.PaymentId;
import com.businessmodel.exception.BadRequestException;
import com.businessmodel.exception.BusinessException;
import com.businessmodel.exception.ResourceNotFoundException;
import com.businessmodel.repository.CustomerRepo;
import com.businessmodel.repository.PaymentRepo;
import com.businessmodel.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepo paymentRepo;
    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public List<AmountDto> getYearlyRevenue() {
        final List<AmountDto> result = paymentRepo.getYearlyRevenue();
        if (result == null) {
            throw new BusinessException("Unable to fetch yearly revenue data");
        }
        return result;
    }

    @Override
    public AmountDto createPayment(final AmountDto amountDto) {
        if (amountDto == null) {
            throw new BadRequestException("Payment payload is required");
        }
        if (amountDto.getCustomerNumber() == null || amountDto.getCustomerNumber() <= 0) {
            throw new BadRequestException("Customer number is required");
        }
        if (amountDto.getCheckNumber() == null || amountDto.getCheckNumber().isBlank()) {
            throw new BadRequestException("Check number is required");
        }
        if (amountDto.getPaymentDate() == null) {
            throw new BadRequestException("Payment date is required");
        }
        if (amountDto.getAmount() == null) {
            throw new BadRequestException("Amount is required");
        }

        final Customer customer = customerRepo.findById(amountDto.getCustomerNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + amountDto.getCustomerNumber()));

        final PaymentId paymentId = new PaymentId();
        paymentId.setCustomerNumber(amountDto.getCustomerNumber());
        paymentId.setCheckNumber(amountDto.getCheckNumber());

        final Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setCustomer(customer);
        payment.setPaymentDate(amountDto.getPaymentDate());
        payment.setAmount(amountDto.getAmount());

        final Payment saved = paymentRepo.save(payment);

        final AmountDto dto = new AmountDto();
        dto.setCustomerNumber(saved.getPaymentId().getCustomerNumber());
        dto.setCheckNumber(saved.getPaymentId().getCheckNumber());
        dto.setPaymentDate(saved.getPaymentDate());
        dto.setAmount(saved.getAmount());
        return dto;
    }

    @Override
    public AmountDto getTotalPaymentAmount(final Integer customerId) {
        if (customerId == null || customerId <= 0) {
            throw new BadRequestException("Invalid customer ID: " + customerId);
        }

        customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

        final BigDecimal total = paymentRepo.sumPaymentByCustomer(customerId);

        if (total == null) {
            throw new BusinessException("No payments found this customer having Id:" + customerId);
        }

        final AmountDto dto = new AmountDto();
        dto.setCustomerNumber(customerId);
        dto.setTotalAmount(total);
        return dto;
    }
}