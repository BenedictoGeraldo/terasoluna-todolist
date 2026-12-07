package todo;

import static org.junit.Assert.assertEquals;

import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.hibernate.validator.constraints.NotBlank;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import todo.app.todo.TodoForm;
import todo.app.todo.TodoForm.TodoCreate;

public class TodoFormTest {
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeClass
    public static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterClass
    public static void closeValidator() {
        validatorFactory.close();
    }

    @Test
    public void emptyTitleMustBeDeclined() {
        //Arrange: setup form with empty title
        TodoForm form = new TodoForm();
        form.setTodoTitle("");

        //Act: run validation to create todo
        Set<ConstraintViolation<TodoForm>> violations = validator.validate(form, TodoCreate.class);

        //Assert: make sure title is declined by NotBlank rule
        assertEquals(1, violations.size());

        ConstraintViolation<TodoForm> violation = violations.iterator().next();

        assertEquals("todoTitle", violation.getPropertyPath().toString());
        assertEquals(
            NotBlank.class,
            violation.getConstraintDescriptor().getAnnotation().annotationType()
        );
    }

    @Test
    public void titleFilledWithSpaceMustBeDeclined() {
        //Arange: setup form filled with space
        TodoForm form = new TodoForm();
        form.setTodoTitle(" ");

        //Act: run validation to create todo
        Set<ConstraintViolation<TodoForm>> violations = validator.validate(form, TodoCreate.class);

        //Assert: make sure title is declined by NotBlank rule
        assertEquals(1, violations.size());
        
        ConstraintViolation<TodoForm>violation = violations.iterator().next();

        assertEquals("todoTitle", violation.getPropertyPath().toString());
        assertEquals(
            NotBlank.class,
            violation.getConstraintDescriptor().getAnnotation().annotationType()
        );
    }
}
