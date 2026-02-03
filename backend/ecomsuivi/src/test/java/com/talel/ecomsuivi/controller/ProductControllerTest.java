package com.talel.ecomsuivi.controller;

import com.talel.ecomsuivi.dto.BrandResponseDTO;
import com.talel.ecomsuivi.service.BrandService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.*;

@WebMvcTest(BrandController.class)
class BrandControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BrandService brandService;

    @Test
    @WithMockUser
    void testGetAllBrands() throws Exception {
        BrandResponseDTO b1 = new BrandResponseDTO();
        b1.setId(1L); b1.setName("Nikee");

        BrandResponseDTO b2 = new BrandResponseDTO();
        b2.setId(2L); b2.setName("Adidass");

        Mockito.when(brandService.getAll()).thenReturn(List.of(b1, b2));

        mockMvc.perform(get("/api/brands")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Nikee")));
    }
}
