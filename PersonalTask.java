// PersonalTask.java
public class PersonalTask extends Task {

    public PersonalTask(String title, String description) {
        super(title, description);
    }

    // Method overriding
    @Override
    public String getDetails() {
        return "[Personal Task]\n" + super.getDetails();
    }
}
