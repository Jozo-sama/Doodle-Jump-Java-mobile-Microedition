/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package doodle_jump;

import java.io.IOException;
import javax.microedition.lcdui.Image;

/**
 *
 * @author USER
 */
public class Doodler extends GameObject {
    
    private Image left, left_jump, right, right_jump;//l'image du doodler
    private int velocityY = 0;
    private int gravity = 5;
    private int impulsion = -100;
    private int direction = 0;
    
    public Doodler(int x, int y, int width, int height) {//le constructeur de la classe
        
        super(x, y, width, height);
        try{
            left = Image.createImage("/doodle_jump/left.png");//on charge image
            left_jump = Image.createImage("/doodle_jump/left_jump.png");//on charge imag
            right = Image.createImage("/doodle_jump/right.png");//on charge image
            right_jump = Image.createImage("/doodle_jump/right_jump.png");//on charge imag
        }
        catch (IOException e){
            System.out.println("Impossible de charger l'image du doodler");
        }
    }
    
    public Image getImage(){//return l'image du doodler pour qu'on puisse le dessiner
        if(direction == 1){//à droite
            if(velocityY <= 0){
                return right_jump;
            }
            else{
                return right;
            }
        }
        else{//à gauche
            if(velocityY <= 0){
                return left_jump;
            }
            else{
                return left;
            }
        }
    }
    
    public void moveDown(){//mouvement du doodler vers le bas
        velocityY += gravity;//on augmente d'abord la vitesse
        y += velocityY / 10;//puis on joue sur le y
    }
    
    public void jump(){//le doodler saute
        velocityY = impulsion;
    }
    
    public int getVelocityY(){//retourne la vitesse de chute du doodler
        return velocityY;
    }
    
    public void moveHorizontal(int dx){//faire bouger le doodler horizontalement
        if(dx > 0){
            direction = 1;//se déplce vers la droite
        }
        else{
            direction = 0;//se déplace vers la gauche
        }
        setX(dx);
    }
    
    public void putLeft(){//mettre le doodler à gauche complètement
        x = 0;
    }
    
    public void putRight(){//mettre le doodler à droite complètement
        x = 240 - 62;
    }
}
