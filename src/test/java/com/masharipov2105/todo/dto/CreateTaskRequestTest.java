package com.masharipov2105.todo.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class CreateTaskRequestTest{

	private CreateTaskRequest cts;

	@BeforeEach
	void setUp(){

		cts = new CreateTaskRequest("title", "description", false);
	}

	@Test
	void titleGetter(){

		assertEquals("title", cts.getTitle());
	}

	@Test
	void descriptionGetter(){

		assertEquals("description", cts.getDescription());
	}

	@Test
	void statusGetter(){

		assertFalse(cts.getStatus());
	}

	@Test
	void titleSetter(){

		cts.setTitle("new title");
		assertEquals("new title", cts.getTitle());
	}

	@Test
	void descriptionSetter(){

		cts.setDescription("new description");
		assertEquals("new description", cts.getDescription());
	}

	@Test
	void statusSetter(){

		cts.setStatus(true);
		assertTrue(cts.getStatus());
	}
}