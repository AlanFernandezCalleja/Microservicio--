package com.example.mscursos;



import com.example.mscursos.Curso;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    // Lista en memoria (por ahora, sin DB)
    private List<Curso> cursos = new ArrayList<>();

    // GET: devolver todos los cursos
    @GetMapping
    public List<Curso> getCursos() {
        return cursos;
    }

    // POST: agregar un curso nuevo
    @PostMapping
    public Curso crearCurso(@RequestBody Curso curso) {
        if (curso.getPrecio()>1){
            cursos.add(curso);
            return curso;
        }else {
            return null;
        }
        
    }
}
