package utez.edu.mx.medicovirtual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import utez.edu.mx.medicovirtual.entity.Paciente;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Buscar pacientes por nombre (case insensitive)
    List<Paciente> findByNombreContainingIgnoreCase(String nombre);

    // Buscar pacientes por edad
    List<Paciente> findByEdad(Integer edad);

    // Buscar pacientes que contengan síntomas específicos
    @Query("SELECT p FROM Paciente p WHERE LOWER(p.sintomas) LIKE LOWER(CONCAT('%', :sintoma, '%'))")
    List<Paciente> findBySintomasContaining(String sintoma);

    // Obtener pacientes ordenados por fecha de registro (más recientes primero)
    List<Paciente> findAllByOrderByFechaRegistroDesc();
}
