package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.entity.Order;
import com.example.interiordesignplatform.repository.OrderRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExcelExportService {

    private final OrderRepository orderRepository;

    public ExcelExportService(
            OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }

    public byte[] exportOrdersToExcel()
            throws Exception {

        List<Order> orders =
                orderRepository.findAll();

        XSSFWorkbook workbook =
                new XSSFWorkbook();

        XSSFSheet sheet =
                workbook.createSheet("Orders");

        Row header = sheet.createRow(0);

        header.createCell(0)
                .setCellValue("Order ID");

        header.createCell(1)
                .setCellValue("Customer");

        header.createCell(2)
                .setCellValue("Product");

        header.createCell(3)
                .setCellValue("Quantity");

        header.createCell(4)
                .setCellValue("Amount");

        header.createCell(5)
                .setCellValue("Status");

        int rowNum = 1;

        for (Order order : orders) {

            Row row =
                    sheet.createRow(rowNum++);

            row.createCell(0)
                    .setCellValue(order.getId());

            row.createCell(1)
                    .setCellValue(order.getCustomerName());

            row.createCell(2)
                    .setCellValue(order.getProductName());

            row.createCell(3)
                    .setCellValue(order.getQuantity());

            row.createCell(4)
                    .setCellValue(order.getTotalAmount());

            row.createCell(5)
                    .setCellValue(
                            order.getOrderStatus()
                                    .name()
                    );
        }

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        workbook.write(out);
        workbook.close();

        return out.toByteArray();
    }
}