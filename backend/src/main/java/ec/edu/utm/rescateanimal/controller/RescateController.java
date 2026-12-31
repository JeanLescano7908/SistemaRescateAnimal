
package ec.edu.utm.rescateanimal.controller;

import ec.edu.utm.rescateanimal.model.Rescate;
import ec.edu.utm.rescateanimal.repository.RescateRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rescates")
public class RescateController {

    private final RescateRepository rescateRepository;

    public RescateController(RescateRepository rescateRepository) {
        this.rescateRepository = rescateRepository;
    }

    // GET: Consultar todos los rescates
    @GetMapping
    public List<Rescate> listarRescates() {
        return rescateRepository.findAll();
    }

    // GET: Consultar un rescate por ID
    @GetMapping("/{id}")
    public ResponseEntity<Rescate> obtenerRescate(@PathVariable Long id) {
        return rescateRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: Registrar un nuevo rescate
    @PostMapping
    public ResponseEntity<Rescate> crearRescate(
            @Valid @RequestBody Rescate rescate) {

        rescate.setId(null);
        Rescate nuevoRescate = rescateRepository.save(rescate);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nuevoRescate);
    }

    // PUT: Actualizar un rescate existente
    @PutMapping("/{id}")
    public ResponseEntity<Rescate> actualizarRescate(
            @PathVariable Long id,
            @Valid @RequestBody Rescate datosRescate) {

        return rescateRepository.findById(id)
                .map(rescate -> {
                    rescate.setTitulo(datosRescate.getTitulo());
                    rescate.setDescripcion(datosRescate.getDescripcion());
                    rescate.setCategoria(datosRescate.getCategoria());
                    rescate.setUrgencia(datosRescate.getUrgencia());
                    rescate.setEstado(datosRescate.getEstado());

                    return ResponseEntity.ok(
                            rescateRepository.save(rescate));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar un rescate
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRescate(@PathVariable Long id) {

        if (!rescateRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        rescateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
