package behavioural.command;

public class CommandClient {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner();
        TurnOnCommand turnOnCommand = new TurnOnCommand(ac);
        TurnOffCommand turnOffCommand = new TurnOffCommand(ac);
        SetTempCommand setTempCommand = new SetTempCommand(24.0, ac);
        RemoteController remoteController = new RemoteController();

        remoteController.setCommand(turnOnCommand);
        remoteController.pressButton();
        System.out.println(ac);

        remoteController.setCommand(turnOffCommand);
        remoteController.pressButton();
        System.out.println(ac);

        remoteController.setCommand(setTempCommand);
        remoteController.pressButton();
        System.out.println(ac);
    }
}
