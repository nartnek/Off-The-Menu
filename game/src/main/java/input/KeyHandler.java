package input;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import core.GamePanel;
import audio.Music;
import audio.SoundEffects;
public class KeyHandler implements KeyListener{
    Music music;
    SoundEffects sound;
    GamePanel gp;

    public boolean upPressed, downPressed, leftPressed, rightPressed;
    public boolean enterPressed;

    public boolean select, enter;
    public boolean paused;
    @Override
    public void keyTyped(KeyEvent e){

    }

    @Override
    public void keyPressed(KeyEvent e){

        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = true;
        }

        if(code == KeyEvent.VK_A){
            leftPressed = true;
        }

        if(code == KeyEvent.VK_S){
            downPressed = true;
        }

        if(code == KeyEvent.VK_D){
            rightPressed = true;
        }

        if(code == KeyEvent.VK_ENTER){
            enterPressed = true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = false;
        }

        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }

        if(code == KeyEvent.VK_S){
            downPressed = false;
        }

        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }

        if(code == KeyEvent.VK_ENTER){
            enterPressed = false;
        }

    }
}
