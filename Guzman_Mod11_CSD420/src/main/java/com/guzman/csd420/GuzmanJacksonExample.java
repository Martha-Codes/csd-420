
package com.guzman.csd420;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;

/**
 * Module 11 - Jackson JSON Example
 * Demonstrates converting a Java invoice into JSON
 * and reading JSON back into a Java object.
 *
 * @author Martha Guzman
 */
public class GuzmanJacksonExample {

    // Represents a simple customer invoice.
    public static class Invoice {
        public int invoiceNumber;
        public String customerName;
        public double amount;
        public boolean paid;

        // Jackson needs a no-argument constructor.
        public Invoice() {
        }

        public Invoice(int invoiceNumber, String customerName,
                       double amount, boolean paid) {
            this.invoiceNumber = invoiceNumber;
            this.customerName = customerName;
            this.amount = amount;
            this.paid = paid;
        }
    }

    public static void main(String[] args) {

        ObjectMapper mapper = new ObjectMapper();

        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        try {
            // Create an invoice using Java.
            Invoice invoice = new Invoice(
                    101, "Maria Lopez", 350.00, false
            );

            // Convert the Java object into JSON.
            String json = mapper.writeValueAsString(invoice);

            System.out.println("=== INVOICE IN JSON FORMAT ===");
            System.out.println(json);

            // Convert the JSON back into a Java object.
            Invoice restoredInvoice =
                    mapper.readValue(json, Invoice.class);

            System.out.println("\n=== INVOICE READ FROM JSON ===");
            System.out.println("Invoice Number: "
                    + restoredInvoice.invoiceNumber);
            System.out.println("Customer: "
                    + restoredInvoice.customerName);
            System.out.println("Amount: $"
                    + restoredInvoice.amount);
            System.out.println("Paid: "
                    + restoredInvoice.paid);

        } catch (IOException e) {
            System.out.println("JSON processing error: "
                    + e.getMessage());
        }
    }
}

