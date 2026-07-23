package org.core.workspace.apps.Tasks.service;


import org.core.workspace.apps.Tasks.dto.request.CreateTaskRequest;
import org.core.workspace.apps.Tasks.dto.request.UpdateTaskRequest;
import org.core.workspace.apps.Tasks.dto.response.TaskResponse;

import java.util.List;
import java.util.UUID;

public interface ITaskService {

    List<TaskResponse> findAll();

    TaskResponse findById(UUID id);

    TaskResponse create(CreateTaskRequest request);

    TaskResponse update(UUID id, UpdateTaskRequest request);

    void delete(UUID id);

    TaskResponse toggleComplete(UUID id);

    TaskResponse toggleMyDay(UUID id);

    TaskResponse toggleImportant(UUID id);

    List<TaskResponse> myDay();

    List<TaskResponse> important();

    List<TaskResponse> planned();
}