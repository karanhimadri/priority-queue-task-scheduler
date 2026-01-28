package SmartTaskScheduler.com.scheduler.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import SmartTaskScheduler.com.scheduler.model.Task;
import SmartTaskScheduler.com.scheduler.service.TaskSchedulerService;

public class AddTaskServlet extends HttpServlet {

  private TaskSchedulerService scheduler;

  @Override
  public void init() throws ServletException {
    // Create scheduler once when servlet loads
    scheduler = new TaskSchedulerService();
    getServletContext().setAttribute("scheduler", scheduler);
  }

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    String taskName = request.getParameter("taskName");
    int priority = Integer.parseInt(request.getParameter("priority"));
    int duration = Integer.parseInt(request.getParameter("duration"));
    long deadline = Long.parseLong(request.getParameter("deadline"));

    // Simple taskId generation (for now)
    int taskId = (int) System.currentTimeMillis();

    Task task = new Task(taskId, taskName, priority, duration, deadline);

    TaskSchedulerService scheduler = (TaskSchedulerService) getServletContext().getAttribute("scheduler");
    scheduler.AddTask(task);

    // Redirect to view page (we’ll create next)
    response.sendRedirect("viewTasks");
  }
}
