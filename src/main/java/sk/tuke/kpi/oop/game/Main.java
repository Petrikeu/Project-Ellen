package sk.tuke.kpi.oop.game;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.backends.lwjgl.LwjglBackend;
import sk.tuke.kpi.oop.game.scanarios.EscapeRoom;
import sk.tuke.kpi.oop.game.scanarios.FirstSteps;
import sk.tuke.kpi.oop.game.scanarios.MissionImpossible;

public class Main {
    public static void main(String[] args){
        WindowSetup windowSetup = new WindowSetup("Project Ellen", 800, 600);
        Game game = new GameApplication(windowSetup, new LwjglBackend());
        Scene scene = new World("EscapeRoom", "maps/escape-room.tmx", new EscapeRoom.Factory());

        FirstSteps firstStepScenario = new FirstSteps();
        scene.addListener(firstStepScenario);

        /*MissionImpossible missionImpossible = new MissionImpossible();
        scene.addListener(missionImpossible);*/
        EscapeRoom escapeRoom = new EscapeRoom();
        scene.addListener(escapeRoom);

        game.getInput().onKeyPressed(Input.Key.ESCAPE, game::stop);

        game.addScene(scene);

        game.start();
    }
}
