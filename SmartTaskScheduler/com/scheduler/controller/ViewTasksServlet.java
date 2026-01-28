package SmartTaskScheduler.com.scheduler.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.PriorityQueue;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import SmartTaskScheduler.com.scheduler.model.Task;
import SmartTaskScheduler.com.scheduler.service.TaskSchedulerService;

public class ViewTasksServlet extends HttpServlet {

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    TaskSchedulerService scheduler = (TaskSchedulerService) getServletContext().getAttribute("scheduler");

    PriorityQueue<Task> tasks = scheduler.getAllTasks();

    out.println("<html><body>");
    out.println("<h2>Scheduled Tasks (Greedy Order)</h2>");

    if (tasks.isEmpty()) {
      out.println("<p>No tasks available</p>");
    } else {
      out.println("<table border='1'>");
      out.println("<tr><th>Name</th><th>Priority</th><th>Duration</th><th>Deadline</th></tr>");

      while (!tasks.isEmpty()) {
        Task t = tasks.poll();
        out.println("<tr>");
        out.println("<td>" + t.getTaskName() + "</td>");
        out.println("<td>" + t.getPriority() + "</td>");
        out.println("<td>" + t.getDuration() + "</td>");
        out.println("<td>" + t.getDeadline() + "</td>");
        out.println("</tr>");
      }

      out.println("</table>");
    }

    out.println("<br><a href='addTask.html'>Add New Task</a>");
    out.println("<br><a href='executeTask'>Execute Next Task</a>");
    out.println("</body></html>");
  }
}
