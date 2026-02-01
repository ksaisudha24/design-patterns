package behavioural.command;

import java.util.Stack;

public class RemoteController {
    ICommand command;
    Stack<ICommand> commandHistory = new Stack<>();

    public void setCommand(ICommand command) {
        this.command = command;
    }

    void pressButton() {
        commandHistory.push(command);
        command.execute();
    }

    void undo() {
        if (commandHistory.isEmpty()) {
            System.out.println("No command to undo");
        }
        commandHistory.peek().undo();
        commandHistory.pop();
    }
}
