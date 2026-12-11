package ceu.student.api.exception;

import java.time.LocalDate;

import lombok.Data;
@Data
public class FilterDto {
	private String dni;
	private String firstName;
	private String lastName;
	private String email;
	private Integer age;
	private String program;
	public Integer getEdad() {
		return dateOfBirth.until(LocalDate.now()).getYears();
	}

	private String gender;
}
