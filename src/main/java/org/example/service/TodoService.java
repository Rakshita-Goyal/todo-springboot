package org.example.service;

import org.example.dto.TodoRequest;
import org.example.dto.TodoResponse;
import org.example.entity.Todo;
import org.example.exception.IdNotFoundException;
import org.example.repository.TodoRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }
    //creating the
public TodoResponse createTodo(TodoRequest dto){
    Todo todo=new Todo();
    todo.setTitle(dto.getTitle());
    todo.setDescription(dto.getDescription());
    todo.setCreatedAt(LocalDateTime.now());
    todo.setCompleted(false);
 return     mapToResponse(todoRepository.save(todo));

}
//map the todo to the response so that
    private TodoResponse mapToResponse(Todo todo){
TodoResponse response=new TodoResponse();
response.setCompleted(todo.isCompleted());
response.setDescription(todo.getDescription());
response.setTitle(todo.getTitle());
response.setUpdatedAt(LocalDateTime.now());
response.setCreatedAt(todo.getCreatedAt());
response.setId(todo.getId());
return response;
    }


public TodoResponse getById(String id){
       Todo todo= todoRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id not present "));
       return mapToResponse(todo);
}
public List<TodoResponse>getAll(){
    return todoRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .toList();
}

    //update
public TodoResponse update(String id,TodoRequest dto){
        Todo todo=todoRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id not present "));
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setUpdatedAt(LocalDateTime.now());
        todoRepository.save(todo);
        return mapToResponse(todo);
    }
    //delete
    public void delete(String id){
todoRepository.deleteById(id);
    }

    //update :mark to completed
public TodoResponse markCompleted(String id){
Todo todo=todoRepository.findById(id).orElseThrow();
todo.setCompleted(true);
return mapToResponse(todoRepository.save(todo));
}


    public List<TodoResponse> getByPages(int pages, int size, String sortBy, String direction) {

        Sort sort=direction.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(pages,size,sort);

        return todoRepository.findAll(pageable)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
}
