package ceu.student.api.controller;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ceu.student.api.dto.request.StudentRequestDto;
import ceu.student.api.dto.response.StudentResponseDto;
import ceu.student.api.exception.FilterDto;
import ceu.student.api.exception.StudentDuplicateException;
import ceu.student.api.exception.StudentNotFoundException;
import ceu.student.api.model.Student;
import ceu.student.api.service.StudentServiceImp;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/student")
@SecurityRequirement(name = "author")
public class StudentController {

	@Autowired
	private StudentServiceImp service;

	@PostMapping()
	public StudentResponseDto create(@Valid @RequestBody StudentRequestDto request) throws StudentDuplicateException {
		return new ModelMapper().map(service.create(new ModelMapper().map(request, Student.class)),
				StudentResponseDto.class);
	}

	@DeleteMapping("/{id}")
	public void remove(@PathVariable Long id) throws StudentNotFoundException {
		service.remove(id);

	}

	@GetMapping("/{id}")
	public StudentResponseDto findById(@PathVariable Long id) throws StudentNotFoundException {
		// TODO Auto-generated method stub
		return new ModelMapper().map(service.findById(id), StudentResponseDto.class);
	}

	@GetMapping("/all")
	public List<StudentResponseDto> findAll() throws StudentNotFoundException {
		// TODO Auto-generated method stub
		return service.findAll().stream().map(s -> new ModelMapper().map(s, StudentResponseDto.class)).toList();
	}

	@GetMapping
	public List<StudentResponseDto> findByAgeRange(@RequestParam Integer minAge, @RequestParam Integer maxAge) {
		return service.findByAgeRange(minAge, maxAge).stream()
				.map(st -> new ModelMapper().map(st, StudentResponseDto.class)).toList();
	}

	public List<StudentResponseDto> search(@RequestParam(required = false) String dni,
			@RequestParam(required = false) String firstName, @RequestParam(required = false) String lastName,
			@RequestParam(required = false) String email,
			@RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate dateofBirth,
			@RequestParam(required = false) String program) {
		FilterDto f = new FilterDto();
		f.setDateOfBirth(dateofBirth);
		f.setDni(dni);
		f.setEmail(email);
		f.setFirstName(firstName);
		f.setLastName(lastName);
		f.setProgram(program);
		return service.search(f).stream().map(fi->new ModelMapper().map(fi, StudentResponseDto.class)).toList();
	}

}
