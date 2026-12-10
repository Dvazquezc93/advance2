package ceu.student.api.dto.request;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Data;
@Data
public class StudentRequestDto {
	@NotBlank
	private String dni;
	@NotBlank
	private String firstName;
	@NotBlank
	private String lastName;
	@NotBlank
	@Email
	private String email;
	@Past
	private LocalDate dateOfBirth;
	@NotBlank
	private String gender;
	@NotBlank
	private String program;
}
