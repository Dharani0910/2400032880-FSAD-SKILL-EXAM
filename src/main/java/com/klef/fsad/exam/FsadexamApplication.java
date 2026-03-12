package com.klef.fsad.exam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class FsadexamApplication implements CommandLineRunner
{

@Autowired
InvoiceRepository repo;

public static void main(String[] args) 
{
SpringApplication.run(FsadexamApplication.class, args);
}

@Override
public void run(String... args) throws Exception 
{

// Insert Records

Invoice i1 = new Invoice("Laptop","12-03-2026","Paid",65000);
Invoice i2 = new Invoice("Mobile","12-03-2026","Pending",25000);

repo.save(i1);
repo.save(i2);


List<Invoice> list = repo.viewAllInvoices();

for(Invoice i : list)
{
System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus()+" "+i.getAmount());
}

}

}