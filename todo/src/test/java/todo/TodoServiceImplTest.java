package todo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.fail;

import static org.mockito.Matchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import org.terasoluna.gfw.common.exception.BusinessException;

import todo.domain.model.Todo;
import todo.domain.repository.todo.TodoRepository;
import todo.domain.service.todo.impl.TodoServiceImpl;

@RunWith(MockitoJUnitRunner.class)
public class TodoServiceImplTest {
    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoServiceImpl todoService;

    @Test
    public void createSuccessWith4TodoUnfinished() {
        //Arange: setup todo condition
        when(todoRepository.countByFinished(false)).thenReturn(4L);
        
        Todo todo = new Todo();
        todo.setTodoTitle("Learn Terasoluna");

        //Act: run create todo
        Todo hasil = todoService.create(todo);

        //Assert: check create todo result
        assertSame(todo, hasil);
        assertEquals("Learn Terasoluna", hasil.getTodoTitle());
        assertNotNull(hasil.getTodoId());
        assertNotNull(hasil.getCreatedAt());
        assertFalse(hasil.isFinished());

        verify(todoRepository).create(todo);
    }

    @Test
    public void createDeclinedIf5TodoUnfinished() {
        //Arrange: setup todo condition
        when(todoRepository.countByFinished(false)).thenReturn(5L);

        Todo todo = new Todo();
        todo.setTodoTitle("Exercise");

        //Act and assert: create must throw BusinessException
        try {
            todoService.create(todo);
            fail("Create seharusnya ditolak ketika ada 5 todo belum selesai");
        } catch (BusinessException expected) {

        }

        verify(todoRepository, never()).create(any(Todo.class));
    }

}