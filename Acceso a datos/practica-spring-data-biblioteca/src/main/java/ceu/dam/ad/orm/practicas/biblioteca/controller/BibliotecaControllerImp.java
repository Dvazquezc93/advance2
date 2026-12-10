package ceu.dam.ad.orm.practicas.biblioteca.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ceu.dam.ad.orm.practicas.biblioteca.dto.request.LibroRequestDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.request.SocioRequestDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.response.CarnetResponseDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.response.LibroResponseDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.response.PrestamoResponseDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.response.PrestamosActivosResponseDto;
import ceu.dam.ad.orm.practicas.biblioteca.dto.response.SocioResponseDto;
import ceu.dam.ad.orm.practicas.biblioteca.model.Libro;
import ceu.dam.ad.orm.practicas.biblioteca.model.Socio;
import ceu.dam.ad.orm.practicas.biblioteca.service.BibliotecaException;
import ceu.dam.ad.orm.practicas.biblioteca.service.BibliotecaServiceImpl;
import ceu.dam.ad.orm.practicas.biblioteca.service.NotFoundException;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RequestMapping("/api/biblioteca/")
@RestController
@SecurityRequirement(name = "Author")
public class BibliotecaControllerImp {
	@Autowired
	private BibliotecaServiceImpl service;

	@PostMapping("/socio")
	public SocioResponseDto altaSocio(@Valid @RequestBody SocioRequestDto socio) throws BibliotecaException {
		Socio s = service.altaSocio(new ModelMapper().map(socio, Socio.class));
		SocioResponseDto s2 = new ModelMapper().map(s, SocioResponseDto.class);
		s2.setUuidCarnet(s.getCarnet().getId());
		return s2;
	}

	@GetMapping("/socio/{dni}")
	public SocioResponseDto consultarSocio(@PathVariable String dni) throws NotFoundException {
		return new ModelMapper().map(service.consultarSocio(dni), SocioResponseDto.class);
	}

	@PostMapping("/libro")
	public LibroResponseDto altaLibro(@Valid @RequestBody LibroRequestDto libro) throws BibliotecaException {

		return new ModelMapper().map(libro, LibroResponseDto.class);
	}

	@GetMapping("/libro")
	public List<LibroResponseDto> buscarLibros(@RequestParam(required = false) Long id,
			@RequestParam(required = false) String isbn, @RequestParam(required = false) String titulo,
			@RequestParam(required = false) String autor, @RequestParam(required = false) String genero, @RequestParam(required = false) Integer ejemplaresDisponibles) {
		Libro l= new Libro();
		l.setAutor(autor);
		l.setEjemplaresDisponibles(ejemplaresDisponibles);
		l.setGenero(genero);
		l.setId(id);
		l.setIsbn(isbn);
		l.setTitulo(titulo);
		
		return service.buscarLibros(l).stream().map(li->new ModelMapper().map(li, LibroResponseDto.class)).toList();
	}
	@PutMapping("/libro/{idLibro}")
	public PrestamoResponseDto prestarLibro(@RequestParam String dniSocio,@PathVariable Long idLibro) throws NotFoundException, BibliotecaException {
		return new ModelMapper().map(service.prestarLibro(dniSocio, idLibro), PrestamoResponseDto.class);
	}
	@PutMapping("/prestamo/{anio}/{numPrestamo}")
	public void devolverLibro(@PathVariable Integer anio, @PathVariable Integer numPrestamo) throws NotFoundException, BibliotecaException {
		service.devolverLibro(anio, numPrestamo);

	}
	@PutMapping("/socio/{dniSocio}/carnet")
	public CarnetResponseDto renovarCarnet(String dniSocio) throws NotFoundException, BibliotecaException {
		return new ModelMapper().map(dniSocio, CarnetResponseDto.class);
	}
	@GetMapping("/socio/{dniSocio}/prestamos")
	public List<PrestamosActivosResponseDto> consultarPrestamosActivos(@PathVariable String dniSocio) throws NotFoundException {
		return service.consultarPrestamosActivos(dniSocio).stream().map(p-> new ModelMapper().map(p, PrestamosActivosResponseDto.class)).toList();
	}

}
