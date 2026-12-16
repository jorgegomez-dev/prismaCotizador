package com.prisma.cotizador.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "quotation")
@Getter
@Setter
@ToString
public class Quotation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "The Client ID is required")
    @Positive(message = "The Client ID must be greater than zero")
    private Long idClient;

    @NotNull(message = "The User ID is required")
    @Positive(message = "The User ID must be greater than zero")
    private Long idUser;

    @NotNull(message = "The Price is required")
    @Positive(message = "The Price must be greater than zero")
    private BigDecimal totalPrice;

    private Instant dateTimeQuote;  //Tracking the local date and time when the quote was made

    private boolean isConfirmed;

    private Instant dataTimeConfirmed; //Tracking the local date and time when the User save the confirmation of Client

    public Quotation() {
    }

    public Quotation(Long id, Long idClient, Long idUser, BigDecimal totalPrice, Instant dateTimeQuote, boolean isConfirmed, Instant dataTimeConfirmed) {
        this.id = id;
        this.idClient = idClient;
        this.idUser = idUser;
        this.totalPrice = totalPrice;
        this.dateTimeQuote = dateTimeQuote;
        this.isConfirmed = isConfirmed;
        this.dataTimeConfirmed = dataTimeConfirmed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Quotation quotation = (Quotation) o;
        return isConfirmed == quotation.isConfirmed && Objects.equals(id, quotation.id) && Objects.equals(idClient, quotation.idClient) && Objects.equals(idUser, quotation.idUser) && Objects.equals(totalPrice, quotation.totalPrice) && Objects.equals(dateTimeQuote, quotation.dateTimeQuote) && Objects.equals(dataTimeConfirmed, quotation.dataTimeConfirmed);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idClient, idUser, totalPrice, dateTimeQuote, isConfirmed, dataTimeConfirmed);
    }
}
