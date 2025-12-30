//package org.example.service;
//
//import org.example.dto.TodoRequest;
//import org.example.entity.Todo;
//import org.example.repository.TodoRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.time.LocalDateTime;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class TodoServiceTest {
//
//    @Mock
//    private TodoRepository todoRepository;
//
//    @InjectMocks
////    private TodoService todoService;
//
//    @Test
//    void createTodo_shouldCreateAndReturnTodoResponse() {
//        // Arrange
//        TodoRequest request = new TodoRequest();
//        request.setTitle("Learn Spring Boot");
//        request.setDescription("Write unit tests");
//
//        Todo savedTodo = new Todo();
//        savedTodo.setId("123");
//        savedTodo.setTitle(request.getTitle());
//        savedTodo.setDescription(request.getDescription());
//        savedTodo.setCompleted(false);
//        savedTodo.setCreatedAt(LocalDateTime.now());
//
//        when(todoRepository.save(any(Todo.class))).thenReturn(savedTodo);
//
//        // Act
//        var response = todoService.createTodo(request);
//
//        // Assert
//        assertNotNull(response);
//        assertEquals("Learn Spring Boot", response.getTitle());
//        assertFalse(response.isCompleted());
//
//        verify(todoRepository, times(1)).save(any(Todo.class));
//    }
//}
