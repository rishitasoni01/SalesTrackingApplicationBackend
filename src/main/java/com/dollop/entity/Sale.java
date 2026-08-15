package com.dollop.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

@Table(name = "sales")
public class Sale {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name="sale_id")
        private Long salId;

        @OneToOne
        @JoinColumn(name = "deal_id")
        private Deal deal;

        @Column(name = "sale_amount")
        private Double saleAmount;

        @Column(name = "invoice_number")
        private String invoiceNumber;

        @Column(name = "sale_date")
        private LocalDate saleDate;
}
