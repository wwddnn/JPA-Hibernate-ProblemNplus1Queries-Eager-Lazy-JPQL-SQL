package com.devsuperior.aulalazy.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.aulalazy.dto.DepartmentDTO;
import com.devsuperior.aulalazy.dto.EmployeeMinDTO;
import com.devsuperior.aulalazy.entities.Department;
import com.devsuperior.aulalazy.entities.Employee;
import com.devsuperior.aulalazy.repositories.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository repository;

	@Transactional(readOnly = true)
	public DepartmentDTO findById(Long id) {
		Optional<Department> result = repository.findById(id);
		return new DepartmentDTO(result.get());
	}

	@Transactional(readOnly = true)
	public List<EmployeeMinDTO> findEmployeesByDepartment(Long id) {
		Optional<Department> result = repository.findById(id); //com o findById fazemos a consulta ao banco de dados para trazer o Departament por id
		List<Employee> list = result.get().getEmployees(); //com o getEmployees vamos ao banco para trazer a lista de Employee
		return list.stream().map(x -> new EmployeeMinDTO(x)).toList(); 
	}
}
