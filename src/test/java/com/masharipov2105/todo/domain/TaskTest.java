package com.masharipov2105.todo.domain;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;

public class TaskTest{

	private Task task;
	private LocalDateTime fixedTime, newTime;

	@BeforeEach
	void setUp(){

		fixedTime = LocalDateTime.of(2026, 12, 16, 14, 07);
		newTime = LocalDateTime.of(2026, 12, 16, 14, 05);
		task = new Task(1, "title", "description", false, fixedTime, fixedTime);
	}

	@Test
	void idgetter(){

		assertEquals(1, task.getId());
	}

	@Test
	void titleGetter(){

		assertEquals("title", task.getTitle());
	}

	@Test
	void descriptionGetter(){

		assertEquals("description", task.getDescription());
	}

	@Test
	void statusGetter(){

		assertFalse(task.getStatus());
	}

	@Test
	void createdAtGetter(){

		assertEquals(fixedTime, task.getCreatedAt());
	}

	@Test
	void updatedAtGetter(){

		assertEquals(fixedTime, task.getUpdatedAt());
	}

    @Test
    void idSetter(){

    	task.setId(2);
    	assertEquals(2, task.getId());
    }

	@Test
	void titleSetter(){

		task.setTitle("new title");
		assertEquals("new title", task.getTitle());
	}

	@Test
	void descriptionSetter(){

		task.setDescription("new description");
		assertEquals("new description", task.getDescription());
	}

	@Test
	void statusSetter(){

		task.setStatus(true);
		assertTrue(task.getStatus());
	}

	@Test
	void createdAtSetter(){

		task.setCreatedAt(newTime);
		assertEquals(newTime, task.getCreatedAt());
	}

	@Test
	void updatedAtSetter(){

		task.setUpdatedAt(newTime);
		assertEquals(newTime, task.getUpdatedAt());
	}
}