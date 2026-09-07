/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package doodle_jump;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 *
 * @author USER
 */
public class GameObject {//classe de bases des objets du jeu qui seront affichés
    
    //les attributs de cette classe sont
    protected int x, y, width, height;//les coordonnées et les dimensions
    
    public GameObject(int x, int y, int width, int height){//le constructeur du jeu
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public int getX(){//retourne l'abscisse de l'objet
        return x;
    }
    
    public int getY(){//retourne l'ordonnée de l'objet
        return y;
    }
    
    public int getWidth(){//retourne la largeur de l'objet
        return width;
    }
    
    public int getHeight(){//retourne la hauteur de l'objet
        return height;
    }
    
    public void setX(int dx){//permet d'augmenter ou de dimunier le x
        x += dx;
    }
    
    public void setY(int dy){//permet de modifier le y
        y += dy;
    }
    
    public boolean intersect(GameObject o){
        if(( x > o.getX() && x < o.getX() + o.getWidth() && y > o.getY() && y < o.getY() + o.getHeight()) ||
            ( x + width> o.getX() && x + width < o.getX() + o.getWidth() && y > o.getY() && y < o.getY() + o.getHeight()) ||
            ( x > o.getX() && x < o.getX() + o.getWidth() && y + height > o.getY() && y + height < o.getY() + o.getHeight()) ||
            ( x + width > o.getX() && x + width < o.getX() + o.getWidth() && y + height > o.getY() && y + height < o.getY() + o.getHeight())){
            return true;
        }
        return false;
    }
    
    public boolean bottomIntersect(GameObject o){
        if(( x > o.getX() && x < o.getX() + o.getWidth() && y + height > o.getY() && y + height < o.getY() + o.getHeight()) ||
            ( x + width > o.getX() && x + width < o.getX() + o.getWidth() && y + height > o.getY() && y + height < o.getY() + o.getHeight())){
            return true;
        }
        return false;
    }
}
