package com.eleicao.integracao;

import com.eleicao.models.Eleitor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EleitorIntegracaoTeste {

    @LocalServerPort
    private int porta;
    private RestTemplate restTemplate = new RestTemplate();
    private String url(String pacote){
        return "http://localhost:" + porta + "/api/eleitores" + pacote;
    }

    @Test
    public void criarNovoEleitorTesteIntegracao(){
        Eleitor eleitor = new Eleitor();
        eleitor.setNome("Richard");
        eleitor.setCpf("12345678900");
        eleitor.setTitulo(234567);

        ResponseEntity<Eleitor> resposta = restTemplate.postForEntity(url("/novo"), eleitor, Eleitor.class);
        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }

    @Test
    public void buscarEleitorTesteIntegracao(){
        Eleitor eleitor = new Eleitor();
        eleitor.setNome("Maria");
        eleitor.setCpf("09876652324");
        eleitor.setTitulo(987654);

        Eleitor criado = restTemplate.postForObject(url("/novo"),eleitor, Eleitor.class);
        ResponseEntity<Eleitor> resposta = restTemplate.getForEntity(url("/" + criado.getCodigo()), Eleitor.class);
        assertEquals(HttpStatus.OK, resposta.getStatusCode());
    }

    @Test
    public void atualizarEleitorTesteIntegracao(){
        Eleitor eleitor = new Eleitor();
        eleitor.setNome("João");
        eleitor.setCpf("12345098764");
        eleitor.setTitulo(913634);

        Eleitor criado = restTemplate.postForObject(url("/novo"),eleitor, Eleitor.class);
        criado.setTitulo(1356952);

        HttpEntity<Eleitor> requisicao = new HttpEntity<>(criado);
        ResponseEntity<Eleitor> resposta = restTemplate.exchange(url("/update/" + criado.getCodigo()), HttpMethod.PUT, requisicao, Eleitor.class);
        assertEquals(HttpStatus.OK, resposta.getStatusCode());
    }

    @Test
    public void removerEleitorTesteIntegracao(){
        Eleitor eleitor = new Eleitor();
        eleitor.setNome("Excluir");

        Eleitor criado =restTemplate.postForObject(url("/novo"),eleitor, Eleitor.class);
        restTemplate.delete(url("/delete/" + criado.getCodigo()));

        try{
            restTemplate.getForEntity(url("/" + criado.getCodigo()), Eleitor.class);
            fail("Deve retornar 404");
        }   catch (HttpClientErrorException.NotFound ex){
            assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        }
    }
}
