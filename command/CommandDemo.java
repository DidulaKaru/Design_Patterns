package command;

public class CommandDemo {
    public static void main(String[] args) {
        Light livingRoomLight = new Light("Living room");
        Command livingRoomLightOn = new LightOnCommand(livingRoomLight);
        Command livingRoomLightOff = new LightOffCommand(livingRoomLight);

        RemoteControl remote = new RemoteControl(1);
        remote.setCommand(0, livingRoomLightOn, livingRoomLightOff);

        System.out.println("Turning the light on:");
        remote.pressOnButton(0);

        System.out.println("Undoing the last command:");
        remote.pressUndoButton();

        System.out.println("Turning the light off:");
        remote.pressOffButton(0);

        System.out.println("Undoing the last command:");
        remote.pressUndoButton();
    }
}
