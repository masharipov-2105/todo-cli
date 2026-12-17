package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ValidationExceptionTest{

	@Test
	void validateException(){

		ValidationException exp = assertThrows(
			ValidationException.class,
			() -> {throw new ValidationException("validate error message");}
		);

		assertEquals("validate error message", exp.getMessage());
	}
}