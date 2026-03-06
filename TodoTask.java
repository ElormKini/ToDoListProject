public class TodoTask {

    private String description;

    /**
     Creating a new task.
     * @param description 
     */
    public TodoTask(String description) {
        this.description = description;
    }

    /**
      Returns the task description.
     @return
     **/
    public String getDescription() {
        return description;
    }

   
    public String toString() {
        return description;
    }
}

