package com.example.session12_ex5.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAll_JSON() throws Exception {
        mockMvc.perform(get("/api/products")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", containsString(MediaType.APPLICATION_JSON_VALUE)))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));
    }

    @Test
    public void testGetAll_XML() throws Exception {
        mockMvc.perform(get("/api/products")
                        .accept(MediaType.APPLICATION_XML))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", containsString(MediaType.APPLICATION_XML_VALUE)));
    }

    @Test
    public void testGetById_Success_JSON() throws Exception {
        mockMvc.perform(get("/api/products/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("iPhone 15 Pro")));
    }

    @Test
    public void testGetById_Success_XML() throws Exception {
        mockMvc.perform(get("/api/products/1")
                        .accept(MediaType.APPLICATION_XML))
                .andExpect(status().isOk())
                .andExpect(xpath("/product/id").string("1"))
                .andExpect(xpath("/product/name").string("iPhone 15 Pro"));
    }

    @Test
    public void testGetById_NotFound() throws Exception {
        mockMvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testAddProduct_JSON() throws Exception {
        String newProductJson = """
                {
                    "name": "iPad Pro",
                    "price": 800.0,
                    "quantity": 12
                }
                """;

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newProductJson)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.name", is("iPad Pro")));
    }

    @Test
    public void testAddProduct_XML() throws Exception {
        String newProductXml = """
                <product>
                    <name>Apple Watch</name>
                    <price>400.0</price>
                    <quantity>15</quantity>
                </product>
                """;

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_XML)
                        .content(newProductXml)
                        .accept(MediaType.APPLICATION_XML))
                .andExpect(status().isCreated())
                .andExpect(xpath("/product/id").exists())
                .andExpect(xpath("/product/name").string("Apple Watch"));
    }

    @Test
    public void testDeleteProduct_Success() throws Exception {
        mockMvc.perform(delete("/api/products/2"))
                .andExpect(status().isNoContent());

        // Verify it is gone
        mockMvc.perform(get("/api/products/2"))
                .andExpect(status().isNotFound());
    }
}
