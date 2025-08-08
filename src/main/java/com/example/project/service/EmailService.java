package com.example.project.service;

public interface EmailService {
    
    /**
     * Send a simple text email
     * @param to recipient email address
     * @param subject email subject
     * @param text email body
     */
    void sendSimpleEmail(String to, String subject, String text);
    
    /**
     * Send an HTML email
     * @param to recipient email address
     * @param subject email subject
     * @param htmlContent HTML email body
     */
    void sendHtmlEmail(String to, String subject, String htmlContent);
    
    /**
     * Send order confirmation email
     * @param to recipient email address
     * @param orderId order ID
     * @param totalAmount order total amount
     */
    void sendOrderConfirmationEmail(String to, Integer orderId, String totalAmount);
    
    /**
     * Send invoice email with PDF attachment
     * @param to recipient email address
     * @param invoiceId invoice ID
     * @param pdfBytes PDF file as byte array
     */
    void sendInvoiceEmail(String to, Integer invoiceId, byte[] pdfBytes);
    
    /**
     * Send password reset email
     * @param to recipient email address
     * @param resetToken password reset token
     */
    void sendPasswordResetEmail(String to, String resetToken);
} 