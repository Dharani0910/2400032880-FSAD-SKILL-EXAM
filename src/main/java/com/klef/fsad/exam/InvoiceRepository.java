package com.klef.fsad.exam;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface InvoiceRepository extends JpaRepository<Invoice,Integer>
{

@Query("from Invoice")
List<Invoice> viewAllInvoices();

}
