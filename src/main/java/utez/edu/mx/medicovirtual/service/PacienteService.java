package utez.edu.mx.medicovirtual.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import utez.edu.mx.medicovirtual.dto.PacienteRequestDTO;
import utez.edu.mx.medicovirtual.dto.PacienteResponseDTO;
import utez.edu.mx.medicovirtual.entity.Paciente;
import utez.edu.mx.medicovirtual.repository.PacienteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteResponseDTO registrarPaciente(PacienteRequestDTO request) {
        Paciente paciente = new Paciente();
        paciente.setNombre(request.getNombre());
        paciente.setEdad(request.getEdad());
        paciente.setSintomas(request.getSintomas());

        Paciente pacienteGuardado = pacienteRepository.save(paciente);
        return convertirADTO(pacienteGuardado);
    }

    public List<PacienteResponseDTO> obtenerTodosPacientes() {
        return pacienteRepository.findAllByOrderByFechaRegistroDesc()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public Optional<PacienteResponseDTO> obtenerPacientePorId(Long id) {
        return pacienteRepository.findById(id)
                .map(this::convertirADTO);
    }

    public List<PacienteResponseDTO> buscarPacientesPorNombre(String nombre) {
        return pacienteRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public List<PacienteResponseDTO> buscarPacientesPorSintomas(String sintoma) {
        return pacienteRepository.findBySintomasContaining(sintoma)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    private PacienteResponseDTO convertirADTO(Paciente paciente) {
        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNombre(),
                paciente.getEdad(),
                paciente.getSintomas(),
                paciente.getFechaRegistro()
        );
    }
}
