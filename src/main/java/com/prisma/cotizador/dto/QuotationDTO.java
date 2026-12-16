package com.prisma.cotizador.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record QuotationDTO(
        Long id,
        Long idClient,
        Long idUser,

        BigDecimal totalPrice,
        Instant dateTimeQuote,  //Tracking the local date and time when the quote was made

        boolean isConfirmed,
        Instant dataTimeConfirmed
) {
}
