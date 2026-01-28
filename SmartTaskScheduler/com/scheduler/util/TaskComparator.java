package SmartTaskScheduler.com.scheduler.util;

import java.util.Comparator;
import SmartTaskScheduler.com.scheduler.model.Task;

public class TaskComparator implements Comparator<Task> {

  @Override
  public int compare(Task t1, Task t2) {

    if (t1.getPriority() != t2.getPriority()) {
      return Integer.compare(t1.getPriority(), t2.getPriority());
    }

    if (t1.getDeadline() != t2.getDeadline()) {
      return Long.compare(t1.getDeadline(), t2.getDeadline());
    }

    return Integer.compare(t1.getDuration(), t2.getDuration());
  }
}
