
package SRM.toDo_List.model;

public class TaskModel {

    private int task_id;
    private String taskname;
    private String status;
    private int user_id;

    public TaskModel() {

    }

    public TaskModel(int task_id, String taskname, String status, int user_id) {
        this.task_id = task_id;
        this.taskname = taskname;
        this.status = status;
        this.user_id = user_id;
    }

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }

    public String getTaskname() {
        return taskname;
    }

    public void setTaskname(String taskname) {
        this.taskname = taskname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
}
