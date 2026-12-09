package todo.domain.repository.todo;

import todo.domain.model.Todo;

import org.apache.ibatis.annotations.Param;

import java.util.Collection;

public interface TodoRepository {

    Todo findOne(@Param("todoId") String todoId);

    Collection<Todo> findAll();

    void create(Todo todo);

    boolean update(Todo todo);

    void delete(Todo todo);

    long countByFinished(@Param("finished") boolean finished);
}