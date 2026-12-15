package com.example.mini_devops;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void listeVideAuDepart() throws Exception {
        mvc.perform(get("/tasks")).andExpect(status().isOk());
    }

    @Test
    void ajoutSansTitreRenvoie400() throws Exception {
        mvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
           .andExpect(status().isBadRequest());
    }

    @Test
    void ajoutAvecTitreRenvoie201() throws Exception {
        mvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"apprendre k8s\"}"))
           .andExpect(status().isCreated());
    }
    @Test
void tacheInexistanteRenvoie404() throws Exception {
    mvc.perform(get("/tasks/999")).andExpect(status().isNotFound());
}

@Test
void tacheExistanteRenvoie200() throws Exception {
    mvc.perform(post("/tasks")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"title\":\"test\"}"))
       .andExpect(status().isCreated());
    mvc.perform(get("/tasks/1")).andExpect(status().isOk());
}
}