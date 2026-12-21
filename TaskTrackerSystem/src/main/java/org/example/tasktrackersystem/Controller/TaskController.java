package org.example.tasktrackersystem.Controller;

import org.example.tasktrackersystem.Api.ApiResponse;
import org.example.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {
    // http://localhost:7002/api/v1/task/add
    ArrayList<Task> tasks = new ArrayList<>();


    @PostMapping("/add")
    public ApiResponse add(@RequestBody Task task) {
        Task newTask = new Task(task.getId(), task.getTitle(), task.getDescription(), "new");
        tasks.add(newTask);
//        String status;
//        for (int i = 1; i < 11; i++) {
//            tasks.add(new Task(task.getId() + i, task.getTitle() + i, task.getDescription() + i, "new"));
        }
        return new ApiResponse("task added successfully");
    }

    @GetMapping("/displayalltasks")
    public ArrayList<Task> displayAllTasks() {
        return tasks;
    }

    @PutMapping("/updatebyid/{id}")
    public ApiResponse updateTaskById(@RequestBody Task updateTask, @PathVariable String id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setStatus(updateTask.getStatus());
                task.setDescription(updateTask.getDescription());
                task.setTitle(updateTask.getTitle());
                return new ApiResponse("task updated successfully: " + task);
            }
        }
        return new ApiResponse("task id not exist!!!");
    }

    @DeleteMapping("/deletetaskbyid/{taskId}")
    public ApiResponse deleteTaskById(@PathVariable String taskId) {
        for (Task task : tasks) {
            if (task.getId().equals(taskId)) {
                tasks.remove(task);
                return new ApiResponse(taskId + ": task deleted successfully");
            }
        }
        return new ApiResponse(taskId + ":  task id not exist!!!");
    }

    @PutMapping("/changestatus/{taskId}/{status}")
    public ApiResponse changeStatus(@PathVariable String taskId, @PathVariable String status) {
        for (Task task : tasks) {
            if (task.getId().equals(taskId)) {
                String statusTemp = task.getStatus();
                task.setStatus(status);
                return new ApiResponse("the current status before changing status is: " + statusTemp + " and task id: " + taskId + " changed status it to " + status + " successfully");
            }
        }
        return new ApiResponse(taskId + ": task id not exist!!!");
    }

    @GetMapping("/searchbytitle/{title}")
    public ArrayList<Task> searchByTitle(@PathVariable String title) {
        ArrayList<Task> taskArrayList = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title))
                taskArrayList.add(task);
        }
        return taskArrayList;
    }

}
