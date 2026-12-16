package com.prisma.cotizador.repository;

import com.prisma.cotizador.entity.Quotation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuotationRepository extends JpaRepository<Quotation, Long>{
    boolean existsByNameAndTypeAndSupplierAndThicknessMM(String name, String type, String color, String supplier, String thicknessMM);

}
