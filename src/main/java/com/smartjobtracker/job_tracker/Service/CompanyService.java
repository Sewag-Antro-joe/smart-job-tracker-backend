package com.smartjobtracker.job_tracker.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.Company;
import com.smartjobtracker.job_tracker.Repository.CompanyRepository;
import com.smartjobtracker.job_tracker.dto.CompanyDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class CompanyService {
	
	private  final CompanyRepository companyRepository;

	public CompanyService(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
		
	}
	
	
	private CompanyDTO mapToDTO(Company company) {
		CompanyDTO dto=new CompanyDTO();
		dto.setId(company.getId());
		dto.setCompanyName(company.getCompanyName());
		dto.setWebsite(company.getWebsite());
		dto.setLocation(company.getLocation());
		dto.setIndustry(company.getIndustry());
		return dto;
	}
	
	private Company mapToEntity(CompanyDTO dto) {
		Company company=new Company();
		company.setCompanyName(dto.getCompanyName());
		company.setLocation(dto.getLocation());
		company.setWebsite(dto.getWebsite());
		company.setIndustry(dto.getIndustry());
		return company;
	}
	public CompanyDTO createCompany(CompanyDTO companyDTO) {
		
		Company company=mapToEntity(companyDTO);
		Company saved=companyRepository.save(company);
		return mapToDTO(saved);
	}
	public CompanyDTO getCompanyById(UUID id) {
		
Company company=companyRepository.findById(id)
.orElseThrow(()->new ResourceNotFoundException("Company not found with id"+id));
return mapToDTO(company);
	}
	
	public List<CompanyDTO> getAllCompanies(){
		return companyRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
		
	}
//	public CompanyDTO updateCompany(UUID id,CompanyDTO dto) {
//		Company company=companyRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found with id"+id));
//		return mapToDTO(company);
//	}
//	
	public CompanyDTO updateCompany(UUID id, CompanyDTO dto) {
		Company company=companyRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found with id"+id));
		company.setCompanyName(dto.getCompanyName());
		company.setLocation(dto.getLocation());
		company.setWebsite(dto.getWebsite());
		company.setIndustry(dto.getIndustry());
		Company updated=companyRepository.save(company);
		return mapToDTO(updated);
		
	}
	public void deleteCompany(UUID id) {
		Company company=companyRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found with is "+id));
		companyRepository.delete(company);
	}
	
	
}
