package com.smartjobtracker.job_tracker.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartjobtracker.job_tracker.Service.CompanyService;
import com.smartjobtracker.job_tracker.dto.CompanyDTO;

@RestController 
@RequestMapping("/company")
public class CompanyController {
	
private final CompanyService companyService;

public CompanyController(CompanyService companyService) {
	this.companyService=companyService;
}

@PostMapping
public CompanyDTO createCompany(@RequestBody CompanyDTO dto) {
	return companyService.createCompany(dto);
}
@GetMapping
public List<CompanyDTO> getAllCompanies(){
	return companyService.getAllCompanies();
}
@GetMapping("/{id}")
public CompanyDTO getCompany(@PathVariable UUID id) {
	return companyService.getCompanyById(id);
}
@PutMapping("/{id}")
public CompanyDTO updateCompany(@PathVariable UUID id,@RequestBody CompanyDTO dto) {
	
	return companyService.updateCompany(id, dto);
}
@DeleteMapping("/{id}")
public String deleteCompany(@PathVariable UUID id) {
	companyService.deleteCompany(id);
	return "Company deleted successfully";
}
}
