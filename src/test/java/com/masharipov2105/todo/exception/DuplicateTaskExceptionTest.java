package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DuplicateTaskExceptionTest{

	@Test
	void duplicateTitle(){

		DuplicateTaskException exp = assertThrows(
			DuplicateTaskException.class,
			() -> {throw new DuplicateTaskException("title");}
		);

		assertEquals("Task already exists: title", exp.getMessage());
	}

	@Test
	void titleGetter(){

		DuplicateTaskException exp = new DuplicateTaskException("Title");

		assertEquals("Title", exp.getTitle());
	}
}