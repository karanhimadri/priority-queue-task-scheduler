package SmartTaskScheduler.com.scheduler.service;

import java.util.PriorityQueue;

import SmartTaskScheduler.com.scheduler.model.Task;
import SmartTaskScheduler.com.scheduler.util.TaskComparator;

public class TaskSchedulerService {
  private PriorityQueue<Task> taskQueue;

  public TaskSchedulerService() {
    taskQueue = new PriorityQueue<>(new TaskComparator());
  }

  public void AddTask(Task task) {
    taskQueue.offer(task);
  }

  public PriorityQueue<Task> getAllTasks() {
    return new PriorityQueue<>(taskQueue);
  }

  public Task executeNextTask() {
    return taskQueue.poll();
  }

  public boolean isEmpty() {
    return taskQueue.isEmpty();
  }

  public int size() {
    return taskQueue.size();
  }

}
