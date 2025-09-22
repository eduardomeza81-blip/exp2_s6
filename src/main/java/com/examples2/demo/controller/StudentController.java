package com.examples2.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.examples2.demo.dto.GananciaDiaDTO;
import com.examples2.demo.Student;
import com.examples2.demo.service.StudentService;
import com.examples2.demo.repository.GananciaDia;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javax.xml.crypto.Data;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
     // DELETE: "eliminar"
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable long id) {
        studentService.eliminar(id);
    }
  // Ganancia de un día puntual: http://localhost:8080/students/ganancias/dia?fecha=2025-09-22
    @GetMapping("/ganancias/dia")
    public BigDecimal gananciaDia(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
    return studentService.gananciaDeDia(fecha);
    }
    // Ganancias por día en un rango:http://localhost:8080/students/ganancias/diarias?desde=2025-09-01&hasta=2025-09-30
    @GetMapping("/ganancias/diarias")
    public List<GananciaDiaDTO> gananciasDiarias(
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
    return studentService.gananciasPorDia(desde, hasta);
    }
}
