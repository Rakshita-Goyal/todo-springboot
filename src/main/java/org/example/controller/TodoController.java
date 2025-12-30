package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.dto.TodoRequest;
import org.example.dto.TodoResponse;
import org.example.entity.Todo;
import org.example.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Todo Apis",description = "crud operations for todo")
@RestController
@RequestMapping("/todo")
public class TodoController {
    private final TodoService todoService;
    public TodoController(TodoService todoService){
        this.todoService=todoService;
    }
@GetMapping("/{id}")
    public ResponseEntity<TodoResponse>getById(@PathVariable String id){
        return  ResponseEntity.ok(todoService.getById(id));
    }
@GetMapping
    public ResponseEntity<List<TodoResponse>>getAll(){
        return ResponseEntity.ok(todoService.getAll());
}
    @Operation(summary = "Create a new Todo")
@PostMapping
    public ResponseEntity<TodoResponse>createTodo(@Valid @RequestBody TodoRequest todoRequest){
        return new ResponseEntity<>(todoService.createTodo(todoRequest), HttpStatus.CREATED);

}
@PutMapping("/complete/{id}")
public ResponseEntity<TodoResponse>markCompleted(@PathVariable String id){
        return  ResponseEntity.ok(todoService.markCompleted(id));
}

@PutMapping("/update/{id}")
public ResponseEntity<TodoResponse>update(@PathVariable String id,@Valid @RequestBody TodoRequest todo){
    return ResponseEntity.ok(todoService.update(id,todo));
}

@DeleteMapping("/delete/{id}")

    public ResponseEntity<Void>delete(@PathVariable String id){
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pages")
    public ResponseEntity<List<TodoResponse>>getAllPages(@RequestParam(defaultValue = "0") int pages,@RequestParam(defaultValue = "10") int size,@RequestParam(defaultValue = "createdAt")String sortBy,@RequestParam(defaultValue = "desc") String direction ){

        return ResponseEntity.ok(todoService.getByPages(pages,size,sortBy,direction));
    }

}
