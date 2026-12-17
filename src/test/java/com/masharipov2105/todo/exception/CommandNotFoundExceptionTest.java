package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CommandNotFoundExceptionTest{

	@Test
	void commandNotFound(){

		CommandNotFoundException exp = assertThrows(
			CommandNotFoundException.class,
			() -> {throw new CommandNotFoundException("hilp");}
		);

		assertEquals("Unknown command: hilp", exp.getMessage());
	}

	@Test
	void commandGetter(){

		CommandNotFoundException exp = new CommandNotFoundException("hilp");
		assertEquals("hilp", exp.getCommand());
	}
}