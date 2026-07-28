package com.eleicao.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.eleicao.models.Eleitor;
import com.eleicao.services.EleitorService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;


public class EleitorControllerTeste {

    private MockMvc mockMvc;
    @Mock
    private EleitorService eleitorService;
    @InjectMocks
    private EleitorController eleitorController;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(eleitorController).build();
    }

    @Test
    public void EleitorEncontrado() throws Exception{
        when(eleitorService.getEleitor(100)).thenReturn(new Eleitor(100,"Paulo","123456",15));
        mockMvc.perform(get("/api/eleitores/{codigo}", 100).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }

    @Test
    public void EleitorNaoEncontrada() throws Exception{
        when(eleitorService.getEleitor(1001)).thenReturn(null);
        mockMvc.perform(get("/api/eleitores/{codigo}", 1001)).andExpect(status().isNotFound());
    }

    @Test
    public void EleitorComCodigoNegativo() throws Exception{
        mockMvc.perform(get("/api/eleitores/{codigo}",-10).accept(MediaType.APPLICATION_JSON)).andExpect(status().isBadRequest());
    }
}
