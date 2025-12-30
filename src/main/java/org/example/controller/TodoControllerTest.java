//package org.example.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.example.dto.TodoRequest;
//import org.example.dto.TodoResponse;
//import org.example.service.TodoService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.time.LocalDateTime;
//
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(TodoController.class)
//class TodoControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private TodoService todoService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Test
//    void createTodo_shouldReturn201() throws Exception {
//        TodoRequest request = new TodoRequest();
//        request.setTitle("Test API");
//        request.setDescription("Controller test");
//
//        TodoResponse response = new TodoResponse();
//        response.setId("1");
//        response.setTitle("Test API");
//        response.setDescription("Controller test");
//        response.setCompleted(false);
//        response.setCreatedAt(LocalDateTime.now());
//
//        when(todoService.createTodo(any())).thenReturn(response);
//
//        mockMvc.perform(post("/todo")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.title").value("Test API"));
//    }
//}
