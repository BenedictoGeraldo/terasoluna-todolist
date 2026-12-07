package todo.app.todo;

import java.io.Serializable;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.hibernate.validator.constraints.NotBlank;

public class TodoForm implements Serializable{

    public interface TodoCreate{
    }

    public interface TodoFinish{
    }

    public interface TodoDelete{
    }
    
    private static final long serialVersionUID = 1L;

    @NotNull(groups = { TodoFinish.class, TodoDelete.class })
    private String todoId;

    @NotBlank(
        groups = { TodoCreate.class},
        message = "Judul tidak boleh kosong"
    )
    @Size(
        max = 30,
        groups = {TodoCreate.class},
        message = "Judul maksimal 30 karakter"
    )
    private String todoTitle;

    public String getTodoId() {
        return todoId;
    }

    public void setTodoId(String todoId) {
        this.todoId = todoId;
    }

    public String getTodoTitle() {
        return todoTitle;
    }

    public void setTodoTitle(String todoTitle) {
        this.todoTitle = todoTitle;
    }
}
