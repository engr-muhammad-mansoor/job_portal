package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company,Long> {
    public Company findCompanyByNameIgnoreCase(String name);
    public Company findCompanyById(long id);

}
