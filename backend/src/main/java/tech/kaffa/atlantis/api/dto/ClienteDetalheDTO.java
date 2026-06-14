package tech.kaffa.atlantis.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import tech.kaffa.atlantis.dominio.modelo.Cliente;

/** Cliente completo, com agregados, para a tela de detalhe. */
public record ClienteDetalheDTO(
        Long id,
        String nome,
        String nomeSocial,
        LocalDate dataNascimento,
        LocalDateTime dataCadastro,
        boolean titular,
        ClienteResumoDTO titularDe,
        EnderecoDTO endereco,
        List<TelefoneDTO> telefones,
        List<DocumentoDTO> documentos,
        List<ClienteResumoDTO> dependentes) {

    public static ClienteDetalheDTO de(Cliente c) {
        return new ClienteDetalheDTO(
                c.getId(),
                c.getNome(),
                c.getNomeSocial(),
                c.getDataNascimento(),
                c.getDataCadastro(),
                c.isTitular(),
                c.getTitular() != null ? ClienteResumoDTO.de(c.getTitular()) : null,
                EnderecoDTO.de(c.getEndereco()),
                c.getTelefones().stream().map(TelefoneDTO::de).toList(),
                c.getDocumentos().stream().map(DocumentoDTO::de).toList(),
                c.getDependentes().stream().map(ClienteResumoDTO::de).toList());
    }
}
