package com.coforge.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.coforge.entities.Bill;
import com.coforge.repository.BillRepository;
import com.coforge.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
class BillingServiceTest {

    @Mock
    private BillRepository billRepo;

    @Mock
    private OrderRepository orderRepo;

    @InjectMocks
    private BillingService billingService;

    @Test
    void payBillShouldMarkBillAsPaidForSupportedMethod() {
        Bill bill = new Bill();
        bill.setBillId(1L);
        bill.setPaymentStatus("PENDING");

        when(billRepo.findById(1L)).thenReturn(Optional.of(bill));
        when(billRepo.save(any(Bill.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Bill paidBill = billingService.payBill(1L, "cash on delivery");

        assertEquals("PAID", paidBill.getPaymentStatus());
        assertEquals("CASH_ON_DELIVERY", paidBill.getPaymentMethod());
        verify(billRepo).save(bill);
    }

    @Test
    void payBillShouldRejectUnsupportedMethod() {
        Bill bill = new Bill();
        bill.setBillId(2L);

        when(billRepo.findById(2L)).thenReturn(Optional.of(bill));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> billingService.payBill(2L, "CARD"));

        assertEquals("Invalid payment method. Choose CASH_ON_DELIVERY, ONLINE, or UPI.", error.getMessage());
    }
}
