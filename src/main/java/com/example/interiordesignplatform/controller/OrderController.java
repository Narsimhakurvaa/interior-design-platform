package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.entity.Order;
import com.example.interiordesignplatform.entity.OrderStatus;
import com.example.interiordesignplatform.service.ExcelExportService;
import com.example.interiordesignplatform.service.OrderService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    private final ExcelExportService excelExportService;

    public OrderController(
            OrderService service,
            ExcelExportService excelExportService) {

        this.service = service;
        this.excelExportService = excelExportService;
    }

    // Place Order

    @PostMapping
    public Order placeOrder(
            @RequestBody Order order) {

        return service.placeOrder(order);
    }

    // Get All Orders

    @GetMapping
    public List<Order> getAllOrders() {

        return service.getAllOrders();
    }

    // Get Order By Id

    @GetMapping("/{id}")
    public Order getOrderById(
            @PathVariable Long id) {

        return service.getOrderById(id);
    }

    // Update Status

    @PutMapping("/{id}/status")
    public Order updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        return service.updateOrderStatus(
                id,
                status
        );
    }

    // Delete Order

    @DeleteMapping("/{id}")
    public String deleteOrder(
            @PathVariable Long id) {

        service.deleteOrder(id);

        return "Order Deleted Successfully";
    }

    // Export Orders To Excel

    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportOrders()
            throws Exception {

        byte[] excelData =
                excelExportService
                        .exportOrdersToExcel();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=orders.xlsx"
                )
                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM
                )
                .body(excelData);
    }
}