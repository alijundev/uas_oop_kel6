package com.kelompok6.projectmanagement.repository;

import java.util.List;
import com.kelompok6.projectmanagement.model.Task;

public interface TaskRepository {
    Task findById(int id);
    List<Task> findByProjectId(int projectId);
    List<Task> findByMemberId(int memberId);
    void save(Task task);
    void updateStatus(int taskId, String status);
    void delete(int id);
}
