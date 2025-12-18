package com.springboot.firstjobapp.company;



import java.util.List;


public interface CompanyService {

    List<Company> gerAllCompanies();
    boolean updateCompanyById(Company company, Long id);
    void createCompany(Company company);
    boolean deleteCompanyByID(Long id);
    Company getCompanyByID(Long id);

}
