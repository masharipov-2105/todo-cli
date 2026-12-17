package com.masharipov2105.todo.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TaskResponseTest{

	private TaskResponse tr;
	private LocalDateTime fixedTime, newTime;

	@BeforeEach
	void setUp(){

		fixedTime = LocalDateTime.of(2026, 12, 16, 14, 07);
		newTime = LocalDateTime.of(2026, 12, 16, 14, 05);
		tr = new TaskResponse(1, "title", "description", false, fixedTime);
	}

	@Test
	void idgetter(){

		assertEquals(1, tr.getId());
	}

	@Test
	void titleGetter(){

		assertEquals("title", tr.getTitle());
	}

	@Test
	void descriptionGetter(){

		assertEquals("description", tr.getDescription());
	}

	@Test
	void statusGetter(){

		assertFalse(tr.getStatus());
	}

	@Test
	void createdAtGetter(){

		assertEquals(fixedTime, tr.getCreatedAt());
	}

    @Test
    void idSetter(){

    	tr.setId(2);
    	assertEquals(2, tr.getId());
    }

	@Test
	void titleSetter(){

		tr.setTitle("new title");
		assertEquals("new title", tr.getTitle());
	}

	@Test
	void descriptionSetter(){

		tr.setDescription("new description");
		assertEquals("new description", tr.getDescription());
	}

	@Test
	void statusSetter(){

		tr.setStatus(true);
		assertTrue(tr.getStatus());
	}

	@Test
	void createdAtSetter(){

		tr.setCreatedAt(newTime);
		assertEquals(newTime, tr.getCreatedAt());
	}
}