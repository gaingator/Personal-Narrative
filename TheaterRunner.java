import org.code.theater.*;
import org.code.media.*;

public class TheaterRunner {
  public static void main(String[] args) {

    /*
     SceneOne images: Pokémon
     Only applies to scene one and does nothing for scene two
    */
    ImageFilter[][] sceneOneImages = {
      { new ImageFilter("tommi-cat-97-ii.png"), new ImageFilter("images-(4)-(2).png"), new ImageFilter("ggg-tiny-2048x0.png"), new ImageFilter("s-l1200.png")  }
    };

    // Instantiate the scenes
    SceneOne scene1 = new SceneOne(sceneOneImages);
    SceneTwo scene2 = new SceneTwo();

    // Draw scenes first (optional)
    scene1.drawScene();
    scene2.drawScene();

    // Play them in order
    Theater.playScenes(scene1, scene2);
  }
}