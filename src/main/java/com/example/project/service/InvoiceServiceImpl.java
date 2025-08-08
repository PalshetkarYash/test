package com.example.project.service;

import com.example.project.dto.InvoiceDTO;
import com.example.project.model.*;
import com.example.project.repository.InvoiceRepository;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    @Transactional
    public void generateInvoiceForOrder(Order order) {
        Invoice invoice = new Invoice();
        invoice.setUser(order.getUser());
        invoice.setInvoiceDate(order.getOrderDate());
        invoice.setStatus(InvoiceStatus.Paid); // Assuming payment is successful at order creation

        for (OrderDetail orderDetail : order.getDetails()) {
            InvoiceDetail invoiceDetail = new InvoiceDetail();
            invoiceDetail.setInvoice(invoice);
            invoiceDetail.setProduct(orderDetail.getProduct());
            invoiceDetail.setQuantity(orderDetail.getQuantity());
            invoiceDetail.setMrpPrice(orderDetail.getMrpPrice());
            invoiceDetail.setLoyalPrice(orderDetail.getLoyalPrice());
            invoiceDetail.setFinalPrice(orderDetail.getFinalPrice());
            invoiceDetail.setPointsEarned(orderDetail.getPointsEarned());
            invoice.getDetails().add(invoiceDetail);
        }

        invoice.setTotalAmount(order.getTotalAmount());
        // Example: 18% tax calculation
        BigDecimal tax = order.getTotalAmount().multiply(new BigDecimal("0.18"));
        invoice.setTaxAmount(tax);
        invoice.setPayableAmount(order.getTotalAmount().add(tax));

        invoiceRepository.save(invoice);
    }

    @Override
    @Transactional
    public InvoiceDTO updateInvoiceStatus(Integer invoiceId, String newStatus) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new EntityNotFoundException("Invoice not found with id: " + invoiceId));

        try {
            InvoiceStatus statusEnum = InvoiceStatus.valueOf(newStatus);
            invoice.setStatus(statusEnum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status value: " + newStatus);
        }

        Invoice updatedInvoice = invoiceRepository.save(invoice);
        return convertToDTO(updatedInvoice);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] generateInvoicePdfForUser(Integer invoiceId, Integer userId) {
        Invoice invoice = invoiceRepository.findByIdWithDetails(invoiceId)
                .orElseThrow(() -> new EntityNotFoundException("Invoice not found: " + invoiceId));

        if (!invoice.getUser().getUserId().equals(userId)) {
            throw new SecurityException("User is not authorized to access this invoice.");
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("Invoice #" + invoice.getInvoiceId()).setBold().setFontSize(20));
        document.add(new Paragraph("Date: " + invoice.getInvoiceDate()));
        if (invoice.getUser() != null) {
            document.add(new Paragraph("Customer: " + invoice.getUser().getUsername()));
        }
        document.add(new Paragraph("\n"));

        Table table = new Table(4);
        table.addHeaderCell("Product");
        table.addHeaderCell("Quantity");
        table.addHeaderCell("Price per Unit");
        table.addHeaderCell("Total");

        for (InvoiceDetail detail : invoice.getDetails()) {
            double pricePerUnit = (double) detail.getFinalPrice() / detail.getQuantity();
            DecimalFormat df = new DecimalFormat("#.00");

            table.addCell(detail.getProduct().getProdName());
            table.addCell(String.valueOf(detail.getQuantity()));
            table.addCell("₹" + df.format(pricePerUnit));
            table.addCell("₹" + detail.getFinalPrice());
        }
        document.add(table);

        document.add(new Paragraph("\nTotal Amount: ₹" + invoice.getTotalAmount()).setBold());
        document.add(new Paragraph("Tax: ₹" + invoice.getTaxAmount()).setBold());
        document.add(new Paragraph("Payable Amount: ₹" + invoice.getPayableAmount()).setBold().setFontSize(14));

        document.close();
        return baos.toByteArray();
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceDTO> getInvoicesForUser(Integer userId) {
        return invoiceRepository.findByUser_UserIdOrderByInvoiceDateDesc(userId)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InvoiceDTO> getInvoiceByIdForUser(Integer invoiceId, Integer userId) {
        return invoiceRepository.findByIdWithDetails(invoiceId)
                .filter(invoice -> invoice.getUser().getUserId().equals(userId)) // Security check
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceDTO> searchInvoices(Integer userId, InvoiceStatus status, LocalDate startDate, LocalDate endDate) {
        Specification<Invoice> spec = (root, query, cb) -> cb.conjunction();

        if (userId != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("user").get("userId"), userId));
        }
        if (status != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), status));
        }
        if (startDate != null && endDate != null) {
            Timestamp start = Timestamp.valueOf(startDate.atStartOfDay());
            Timestamp end = Timestamp.valueOf(endDate.plusDays(1).atStartOfDay());
            spec = spec.and((root, query, cb) -> cb.between(root.get("invoiceDate"), start, end));
        }

        return invoiceRepository.findAll(spec).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private InvoiceDTO convertToDTO(Invoice invoice) {
        List<InvoiceDTO.InvoiceDetailDTO> detailDTOs = invoice.getDetails().stream()
                .map(d -> new InvoiceDTO.InvoiceDetailDTO(
                        d.getProduct().getProdName(),
                        d.getQuantity(),
                        d.getMrpPrice(),
                        d.getFinalPrice()
                )).collect(Collectors.toList());

        return new InvoiceDTO(
                invoice.getInvoiceId(),
                invoice.getInvoiceDate(),
                invoice.getStatus().name(),
                invoice.getTotalAmount(),
                invoice.getTaxAmount(),
                invoice.getPayableAmount(),
                detailDTOs
        );
    }
}