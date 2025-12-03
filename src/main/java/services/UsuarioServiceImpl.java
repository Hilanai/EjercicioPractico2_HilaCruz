package services;

import plataforma.academica.domain.Rol;
import plataforma.academica.domain.Usuario;
import plataforma.academica.repository.RolRepository;
import plataforma.academica.repository.UsuarioRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final JavaMailSender mailSender;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              RolRepository rolRepository,
                              JavaMailSender mailSender) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.mailSender = mailSender;
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    @Transactional
    public Usuario registrarUsuario(Usuario usuario) {
        if (usuario.getRol() == null) {
            Rol rolEstudiante = rolRepository.findByNombre("ESTUDIANTE")
                    .orElseThrow(() -> new IllegalStateException("Rol ESTUDIANTE no existe"));
            usuario.setRol(rolEstudiante);
        }

        Usuario guardado = usuarioRepository.save(usuario);

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(guardado.getEmail());
        msg.setSubject("Confirmación de registro");
        msg.setText("Hola " + guardado.getNombre() + ", tu registro fue exitoso.");
        mailSender.send(msg);

        return guardado;
    }
}
