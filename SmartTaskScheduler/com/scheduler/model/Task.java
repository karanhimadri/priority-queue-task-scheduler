package SmartTaskScheduler.com.scheduler.model;

public class Task {
  private int taskId;
  private String taskName;
  private int priority; // 1 = High & 5 = low
  private int duration;
  private long deadline;
  private String status;

  public Task(int tId, String tName, int priority, int duration, long deadline) {
    this.taskId = tId;
    this.taskName = tName;
    this.priority = priority;
    this.duration = duration;
    this.deadline = deadline;
    this.status = "PENDING";
  }

  // Getters
  public int getTaskId() {
    return taskId;
  }

  public String getTaskName() {
    return taskName;
  }

  public int getPriority() {
    return priority;
  }

  public int getDuration() {
    return duration;
  }

  public long getDeadline() {
    return deadline;
  }

  public String getStatus() {
    return status;
  }

  // Setter for status update
  public void setStatus(String status) {
    this.status = status;
  }

}
