package com.masharipov2105.todo.repository;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import com.masharipov2105.todo.domain.Task;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import java.time.LocalDateTime;

public class InMemoryTaskRepositoryImplTest{

	private Task task1, task2, task3;
	private InMemoryTaskRepositoryImpl repo;
	private LocalDateTime simpleTime1, simpleTime2;

	@BeforeEach
	void setUp(){

		simpleTime1 = LocalDateTime.of(2026, 12, 18, 13,38);
		simpleTime2 = LocalDateTime.of(2026, 12, 18, 14,35);

		task1 = new Task("Simple title", "Simple description", false, simpleTime1, simpleTime2);
		task2 = new Task("Monday", "Monday works", true, simpleTime1, simpleTime1);
		task3 = new Task("Friday", "Friday works", false, simpleTime1, simpleTime2);

		repo = new InMemoryTaskRepositoryImpl();
	}

	@Test
	void RepositoryCreateTask(){

		Task response = repo.createTask(task1);

		assertEquals(1, response.getId());
		assertEquals("Simple title", response.getTitle());
		assertEquals("Simple description", response.getDescription());
		assertFalse(response.getStatus());
		assertEquals(simpleTime1, response.getCreatedAt());
		assertEquals(simpleTime2, response.getUpdatedAt());
	}

	@Test
	void repositoryFindAllForEmpty(){

		assertTrue(repo.findAll().isEmpty());
	}

	@Test
	void repositoryFindAllNotEmpty(){

		repo.createTask(task1);
		repo.createTask(task2);
		repo.createTask(task3);

		assertEquals(3, repo.findAll().size());
		assertEquals("Simple title", repo.findAll().get(0).getTitle());
		assertEquals("Monday", repo.findAll().get(1).getTitle());
		assertEquals("Friday", repo.findAll().get(2).getTitle());
	}

	@Test
	void repositoryFindByStatusForTrue(){

		repo.createTask(task1);
		repo.createTask(task2);
		repo.createTask(task3);

		assertEquals(1, repo.findByStatus(true).size());
		assertEquals("Monday", repo.findByStatus(true).get(0).getTitle());
	}

	@Test
	void repositoryFindByStatusForFalse(){

		repo.createTask(task1);
		repo.createTask(task2);
		repo.createTask(task3);

		assertEquals(2, repo.findByStatus(false).size());
		assertEquals("Simple title", repo.findByStatus(false).get(0).getTitle());
		assertEquals("Friday", repo.findByStatus(false).get(1).getTitle());
	}

	@Test
	void repositoryFIndByIdForNull(){

		assertNull(repo.findById(1));
	}

	@Test
	void repositoryFindByIdNotNull(){

		repo.createTask(task1);
		repo.createTask(task2);
		repo.createTask(task3);

		assertEquals("Friday", repo.findById(3).getTitle());
		assertEquals("Monday", repo.findById(2).getTitle());
	}

	@Test
	void repositoryFindByResultForNull(){

		assertNull(repo.findByTitle("Monday"));
	}

	@Test
	void repositoryFindByTitleNotNull(){

		repo.createTask(task1);
		repo.createTask(task2);
		repo.createTask(task3);

		assertEquals("Monday", repo.findByTitle("Monday").getTitle());		
	}

	@Test
	void repositoryUpdateTaskForNull(){

		assertNull(repo.updateTask(1, task1));
	}

	@Test
	void repositoryUpdateTaskNotNull(){

		repo.createTask(task1);

		assertEquals("Simple title", repo.findById(1).getTitle());
		repo.updateTask(1, task2);
		assertEquals("Monday", repo.findById(1).getTitle());

	}

	@Test
	void repositoryUpdateStatusForNull(){

		assertNull(repo.updateStatus(1, true));
	}

	@Test
	void repositoryUpdayeStatusForTrue(){

		repo.createTask(task1);
		assertFalse(repo.findById(1).getStatus());

		repo.updateStatus(1, true);
		assertTrue(repo.findById(1).getStatus());

	}

	@Test
	void repositoryUpdateStatusForFalse(){

		repo.createTask(task2);
		assertTrue(repo.findById(1).getStatus());

		repo.updateStatus(1, false);
		assertFalse(repo.findById(1).getStatus());
	}

	@Test
	void repositoryUpdateForNull(){

		assertFalse(repo.delete(1));

		repo.createTask(task1);

		assertTrue(repo.delete(1));
	}
}