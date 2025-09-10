package net.apps.rsapp.service;
import java.util.List;

import net.apps.rsapp.dto.UsuarioDTO;

public interface UsuarioService {
    public UsuarioDTO createUsuario(UsuarioDTO usuarioDTO);
    public List<UsuarioDTO> readUsuarios();
    public void deleteUsuario(String usuarioId);
}
