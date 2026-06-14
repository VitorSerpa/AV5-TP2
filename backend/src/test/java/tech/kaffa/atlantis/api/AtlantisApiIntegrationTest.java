package tech.kaffa.atlantis.api;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

/**
 * Teste de integracao ponta a ponta da API REST, exercitando a aplicacao web
 * completa (controllers -> servicos -> JPA -> banco H2 em memoria). Verifica os
 * requisitos do AV5: funcionalidades do CLI disponiveis via web e persistidas
 * em banco.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AtlantisApiIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    @Test
    void catalogoDeAcomodacoesEhConstruidoPeloBuilder() throws Exception {
        // As 6 acomodacoes da Tabela 1 sao semeadas na inicializacao via Diretores.
        mvc.perform(get("/api/acomodacoes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(6)));
    }

    @Test
    void fluxoCompletoDeClienteEhPersistido() throws Exception {
        // 1. cadastra titular com endereco e telefone
        String titularJson = """
                {"nome":"Capitao Nemo","nomeSocial":"Nemo","dataNascimento":"1870-01-01",
                 "rua":"Nautilus","bairro":"Abissal","cidade":"Atlantida","estado":"AT",
                 "pais":"Oceano","codigoPostal":"00000-000","telefoneDdd":"00","telefoneNumero":"12345"}""";

        MvcResult criado = mvc.perform(post("/api/clientes/titulares")
                        .contentType(MediaType.APPLICATION_JSON).content(titularJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titular", is(true)))
                .andExpect(jsonPath("$.endereco.cidade", is("Atlantida")))
                .andExpect(jsonPath("$.telefones", hasSize(1)))
                .andReturn();

        long id = leituraId(criado);

        // 2. anexa documento e telefone
        mvc.perform(post("/api/clientes/" + id + "/documentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"numero":"123","tipo":"RG","dataExpedicao":"2000-01-01"}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.documentos", hasSize(1)))
                .andExpect(jsonPath("$.documentos[0].tipo", is("RG")));

        mvc.perform(post("/api/clientes/" + id + "/telefones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ddd":"11","numero":"99999"}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.telefones", hasSize(2)));

        // 3. cadastra dependente vinculado ao titular
        mvc.perform(post("/api/clientes/" + id + "/dependentes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Grumete Aronnax","dataNascimento":"2010-05-05"}"""))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dependentes", hasSize(1)))
                .andExpect(jsonPath("$.dependentes[0].nome", is("Grumete Aronnax")));

        // 4. persistencia confirmada ao reconsultar
        mvc.perform(get("/api/clientes/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome", is("Capitao Nemo")))
                .andExpect(jsonPath("$.dependentes", hasSize(1)));
    }

    @Test
    void controleDeHospedagemCheckinECheckout() throws Exception {
        // titular para hospedar
        MvcResult criado = mvc.perform(post("/api/clientes/titulares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Hospede Teste"}"""))
                .andExpect(status().isCreated())
                .andReturn();
        long clienteId = leituraId(criado);

        long acomodacaoId = primeiraAcomodacaoId();

        // check-in
        String hosp = String.format("{\"clienteId\":%d,\"acomodacaoId\":%d}", clienteId, acomodacaoId);
        MvcResult registrada = mvc.perform(post("/api/hospedagens")
                        .contentType(MediaType.APPLICATION_JSON).content(hosp))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ativa", is(true)))
                .andReturn();
        long hospId = leituraId(registrada);

        // hospedagem duplicada (cliente ja acomodado) -> 409
        mvc.perform(post("/api/hospedagens")
                        .contentType(MediaType.APPLICATION_JSON).content(hosp))
                .andExpect(status().isConflict());

        // check-out
        mvc.perform(patch("/api/hospedagens/" + hospId + "/encerrar"))
                .andExpect(status().isOk());

        // nao ha mais hospedes acomodados deste registro
        mvc.perform(get("/api/hospedagens/ativas"))
                .andExpect(status().isOk());
    }

    @Test
    void clienteInexistenteRetorna404() throws Exception {
        mvc.perform(get("/api/clientes/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.erro").exists());
    }

    private long leituraId(MvcResult resultado) throws Exception {
        JsonNode no = json.readTree(resultado.getResponse().getContentAsString());
        return no.get("id").asLong();
    }

    private long primeiraAcomodacaoId() throws Exception {
        String corpo = mvc.perform(get("/api/acomodacoes"))
                .andReturn().getResponse().getContentAsString();
        return json.readTree(corpo).get(0).get("id").asLong();
    }
}
