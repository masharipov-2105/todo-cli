package com.masharipov2105.todo.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class UpdateTaskRequestTest{

	private UpdateTaskRequest utr;

	@BeforeEach
	public void setUp(){

		utr = new UpdateTaskRequest();
	}

	@Test
	void titleGetter(){

		assertNull(utr.getTitle());
	}

	@Test
	void descriptionGetter(){

		assertNull(utr.getDescription());
	}

	@Test
	void titleSetter(){

		utr.setTitle("title");

		assertEquals("title", utr.getTitle());
		assertNull(utr.getDescription());
	}

	@Test
	void descriptionSetter(){

		utr.setDescription("description");

		assertNull(utr.getTitle());
		assertEquals("description", utr.getDescription());
	}

	@Test
	void bothSetter(){

		utr.setTitle("title");
		utr.setDescription("description");

		assertEquals("title", utr.getTitle());
		assertEquals("description", utr.getDescription());
	}
}