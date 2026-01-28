package SmartTaskScheduler.com.scheduler.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import SmartTaskScheduler.com.scheduler.model.Task;
import SmartTaskScheduler.com.scheduler.service.TaskSchedulerService;

public class ExecuteTaskServlet extends HttpServlet {

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    TaskSchedulerService scheduler = (TaskSchedulerService) getServletContext().getAttribute("scheduler");

    out.println("<html><body>");
    out.println("<h2>Task Execution</h2>");

    if (scheduler == null || scheduler.isEmpty()) {
      out.println("<p>No tasks available to execute.</p>");
    } else {
      Task task = scheduler.executeNextTask();
      task.setStatus("EXECUTED");

      out.println("<p><b>Executed Task:</b></p>");
      out.println("<ul>");
      out.println("<li>Name: " + task.getTaskName() + "</li>");
      out.println("<li>Priority: " + task.getPriority() + "</li>");
      out.println("<li>Duration: " + task.getDuration() + " minutes</li>");
      out.println("<li>Deadline: " + task.getDeadline() + "</li>");
      out.println("</ul>");
    }

    out.println("<br>");
    out.println("<a href='viewTasks'>View Remaining Tasks</a><br>");
    out.println("<a href='addTask.html'>Add New Task</a>");

    out.println("</body></html>");
  }
}
