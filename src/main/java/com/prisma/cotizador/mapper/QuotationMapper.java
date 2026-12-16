package com.prisma.cotizador.mapper;

import com.prisma.cotizador.dto.QuotationDTO;
import com.prisma.cotizador.entity.Quotation;

public class QuotationMapper {
    public static QuotationDTO toDTO(Quotation quotation){
        return new QuotationDTO(
                quotation.getId(),
                quotation.getIdClient(),
                quotation.getIdUser(),
                quotation.getTotalPrice(),
                quotation.getDateTimeQuote(),
                quotation.isConfirmed(),
                quotation.getDataTimeConfirmed()
        );
    }

    public static Quotation toEntity(QuotationDTO quotationDTO){
        return new Quotation(
                quotationDTO.id(),
                quotationDTO.idClient(),
                quotationDTO.idUser(),
                quotationDTO.totalPrice(),
                quotationDTO.dateTimeQuote(),
                quotationDTO.isConfirmed(),
                quotationDTO.dataTimeConfirmed()
        );
    }
}
