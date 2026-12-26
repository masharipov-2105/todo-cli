package com.masharipov2105.todo.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import com.masharipov2105.todo.dto.*;
import com.masharipov2105.todo.domain.Task;
import com.masharipov2105.todo.exception.*;
import com.masharipov2105.todo.repository.*;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class TaskServiceImplTest{

	private TaskRepository repo;
	private TaskService service;
	private LocalDateTime simpleTime = LocalDateTime.of(2026, 12, 21, 19, 26);
	private CreateTaskRequest req1, req2, req3;
	private UpdateTaskRequest updated, updated2;

	@BeforeEach
	void setUp(){

		repo = new InMemoryTaskRepositoryImpl();
		service = new TaskServiceImpl(repo, simpleTime);

		req1 = new CreateTaskRequest("title1", "description1", false);
		req2 = new CreateTaskRequest("title2", "description2", true);
		req3 = new CreateTaskRequest("title1 ", "description1", false);
		
		updated = new UpdateTaskRequest();
		updated.setTitle("new title1");
		updated.setDescription("new description1");
		
		updated2 = new UpdateTaskRequest();
		updated2.setTitle("title1");
	}

	@Test
	void serviceCreateTaskNullRequest(){

		ValidationException exp = assertThrows(

 			ValidationException.class,
 			() -> {service.createTask(null);}
		);

		assertEquals("Request must not be null", exp.getMessage());
	}

	@Test
	void serviceCreateTaskNullTitle(){

		CreateTaskRequest req = new CreateTaskRequest(

			null,
			"description",
			false
		);

		ValidationException exp = assertThrows(

 			ValidationException.class,
 			() -> {service.createTask(req);}
		);

		assertEquals("Title must not be null", exp.getMessage());
	}

	@Test
	void serviceCreateTaskEmptyTitle(){

		CreateTaskRequest req = new CreateTaskRequest(

			"  ",
			"description",
			false
		);

		ValidationException exp = assertThrows(

 			ValidationException.class,
 			() -> {service.createTask(req);}
		);

		assertEquals("Title must not be empty", exp.getMessage());
	}

	@Test
	void serviceCreateTaskInvalidTitle(){

		CreateTaskRequest req = new CreateTaskRequest(

			"ld",
			"description",
			false
		);

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.createTask(req);}
		);

		assertEquals("Title length must be between " + TaskServiceImpl.TITLE_MIN_LENGTH + " and " + TaskServiceImpl.TITLE_MAX_LENGTH + " characters", exp.getMessage());
	}

	@Test
	void serviceCreateTaskInvalidDescription(){

		CreateTaskRequest req = new CreateTaskRequest(

			"title",
			"de",
			false
		);

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.createTask(req);}
		);

		assertEquals("Description length must be between " + TaskServiceImpl.DESCRIPTION_MIN_LENGTH + " and " + TaskServiceImpl.DESCRIPTION_MAX_LENGTH + " characters", exp.getMessage());
	}

	@Test
	void serviceFindByIdInvalidId(){

		service.createTask(req1);
		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.findById(0);}
		);

		assertEquals("Id must be positive", exp.getMessage());
	}

	@Test
	void serviceFindByTitileNullTitle(){

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.findByTitle(null);}
		);

		assertEquals("Title must not be null", exp.getMessage());
	}

	@Test
	void serviceFindByTitleInvalidTitle(){

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.findByTitle("ti");}
		);

		assertEquals("Title length must be between " + TaskServiceImpl.TITLE_MIN_LENGTH + " and " + TaskServiceImpl.TITLE_MAX_LENGTH + " characters", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskInvalidId(){

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.updateTask(-1, updated);}
		);

		assertEquals("Id must be positive", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskNullRequest(){

		service.createTask(req1);

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.updateTask(1, null);}
		);

		assertEquals("Request must not be null", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskInvalidTitle(){

		service.createTask(req1);

		UpdateTaskRequest update = new UpdateTaskRequest();
		update.setTitle("ti");

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.updateTask(1, update);}
		);

		assertEquals("Title length must be between " + TaskServiceImpl.TITLE_MIN_LENGTH + " and " + TaskServiceImpl.TITLE_MAX_LENGTH + " characters", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskInvalidDescription(){

		service.createTask(req1);

		UpdateTaskRequest update = new UpdateTaskRequest();
		update.setDescription("di");

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.updateTask(1, update);}
		);

		assertEquals("Description length must be between " + TaskServiceImpl.DESCRIPTION_MIN_LENGTH + " and " + TaskServiceImpl.DESCRIPTION_MAX_LENGTH + " characters", exp.getMessage());
	}

	@Test
	void serviceCreateTaskDuplicateTask2(){

		service.createTask(req1);

		DuplicateTaskException exp = assertThrows(

			DuplicateTaskException.class,
			() -> {service.createTask(req3);}
		);

		assertEquals("Task already exists: title1", exp.getMessage());

	}

	@Test
	void serviceUpdateStatusInvalidId(){

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.updateStatus(-1, true);}
		);

		assertEquals("Id must be positive", exp.getMessage());
	}

	@Test
	void serviceDeleteTaskInvalidId(){

		ValidationException exp = assertThrows(

			ValidationException.class,
			() -> {service.deleteTask(-1);}
		);

		assertEquals("Id must be positive", exp.getMessage());
	}

	@Test
	void serviceCreateTask(){

		TaskResponse resp = service.createTask(req1);
		assertEquals(req1.getTitle(), resp.getTitle());
		assertEquals(req1.getDescription(), resp.getDescription());
		assertEquals(req1.getStatus(), resp.getStatus());
		assertEquals(simpleTime, resp.getCreatedAt());
	}

	@Test
	void serviceCreateTaskDuplicateTask(){

		TaskResponse resp = service.createTask(req1);

		DuplicateTaskException exp = assertThrows(

			DuplicateTaskException.class,
			() -> {service.createTask(req1);}
		);

		assertEquals("Task already exists: title1", exp.getMessage());
	}

	@Test
	void serviceFindAllForEmpty(){

		assertTrue(service.findAll().isEmpty());
		service.createTask(req1);
		assertFalse(service.findAll().isEmpty());
	}


	@Test
	void serviceFindAllForNotEmpty(){

		service.createTask(req1);
		service.createTask(req2);

		assertEquals(2, service.findAll().size());
		assertEquals("title1", service.findAll().get(0).getTitle());
		assertEquals("title2", service.findAll().get(1).getTitle());
	}

	@Test
	void serviceFindByStatusForEmpty(){

		assertTrue(service.findByStatus(true).isEmpty());
		assertTrue(service.findByStatus(false).isEmpty());
	}

	@Test
	void serviceFindByStatusForNotEmpty(){

		service.createTask(req1);
		service.createTask(req2);

		assertEquals(1, service.findByStatus(true).size());
		assertEquals(1, service.findByStatus(false).size());

		assertEquals("title2", service.findByStatus(true).get(0).getTitle());
		assertEquals("title1", service.findByStatus(false).get(0).getTitle());
	}

	@Test
	void serviceFindByIdForNull(){

		assertNull(service.findById(1));
	}

	@Test
	void serviceFindByIdForNotNull(){

		service.createTask(req1);
		service.createTask(req2);

		assertEquals("title1", service.findById(1).getTitle());
		assertEquals("title2", service.findById(2).getTitle());
	}

	@Test
	void serviceFindByTitleForNull(){

		assertNull(service.findByTitle("title1"));
	}

	@Test
	void serviceFindByTitleForNotNull(){

		service.createTask(req1);
		service.createTask(req2);

		assertEquals("title1", service.findByTitle("title1").getTitle());
		assertEquals("title2", service.findByTitle("title2").getTitle());
	}

	@Test
	void serviceUpdateTaskNotFound(){

		TaskNotFoundException exp = assertThrows(

			TaskNotFoundException.class,
			() -> {service.updateTask(1, updated);}
		);

		assertEquals("task not found: id = 1", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskSuccess(){

		TaskResponse resp1 = service.createTask(req1);

		assertEquals("title1", resp1.getTitle());
		assertEquals("description1", resp1.getDescription());

		TaskResponse resp2 = service.updateTask(1, updated);

		assertEquals("new title1", resp2.getTitle());
		assertEquals("new description1", resp2.getDescription());
	}

	@Test
	void serviceUpdateTaskDuplicateTask(){

		service.createTask(req1);
		service.createTask(req2);

		DuplicateTaskException exp = assertThrows(

			DuplicateTaskException.class,
			() -> {service.updateTask(2, updated2);}
		);

		assertEquals("Task already exists: title1", exp.getMessage());
	}

	@Test
	void serviceUpdateTaskForSelfTitle(){

		TaskResponse resp1 = service.createTask(req1);

		TaskResponse resp2 = service.updateTask(1, updated2);

		assertEquals(resp1.getTitle(), resp2.getTitle());

	}

	@Test
	void serviceUpdateStatusTaskNotFound(){

		TaskNotFoundException exp = assertThrows(

			TaskNotFoundException.class,
			() -> {service.updateStatus(1, true);}
		);

		assertEquals("task not found: id = 1", exp.getMessage());
	}

	@Test
	void serviceUpdateStatus(){

		TaskResponse resp1 = service.createTask(req1);

		TaskResponse resp2 = service.updateStatus(1, !resp1.getStatus());

		assertTrue(resp1.getStatus() != resp2.getStatus());
	}

	@Test
	void serviceDeleteTasktaskNotFound(){

		TaskNotFoundException exp = assertThrows(

			TaskNotFoundException.class,
			() -> {service.deleteTask(1);}
		);

		assertEquals("task not found: id = 1", exp.getMessage());
	}

	@Test
	void serviceDeleteTask(){

		service.createTask(req1);

		assertEquals(1, service.findAll().size());

		service.deleteTask(1);

		assertTrue(service.findAll().isEmpty());
	}
}