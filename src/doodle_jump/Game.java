/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package doodle_jump;

import java.io.IOException;
import java.util.Random;
import javax.microedition.lcdui.*;
/**
 *
 * @author USER
 */
public class Game extends Canvas {//on crée notre classe game qui va hériter de la classe Canvas
    
    //les attributs de la classe
    private boolean running = true;//ce boolean indique que le jeu continue à tourner
    private int rectX = 0;
    private Image backgroundImage;//'image d'arrière plan du jeu
    private Image greenPlatform;//l'image de la plateform verte
    private Doodler doodler;
    private boolean moveRight = false;//boolean pour fluidité du mouvement
    private boolean moveLeft = false;//boolean pour fluidité du mouvement
    private GameObject[] platforms = new GameObject[12];//un tableau de platforms
    private int spaceBetweenPlatform = 60;
    private int maxSpaceBetweenPlatform = 100;
    private int slideLine = 120;//la ligne de dépassement
    private Random random = new Random();//ajout d'un générateur de nombre aléatoire
    private Image allPlatform;//ceci contiendra toutes les plateformes du jeu
    private int platformNumber = 8;
    private int score = 1;
    private int pas = 0;//sera utilisé pour augmenter le spaceBetweenPlatform
    
    public Game(){//le constructeur de la classe mais aussi la méthode qui va initialiser les éléments du jeu
        
        // Masque la barre de titre et passe en plein écran (MIDP 2.0)
        setFullScreenMode(true);
        //on va commencer par charger l'arrière plan du jeu
        try {
                backgroundImage = Image.createImage("/doodle_jump/background.png");
                greenPlatform = Image.createImage("/doodle_jump/platform.png");
            }
        catch(IOException e){
            System.out.println("Impossible de charger l'image");
        }
        
        //on crée maintenant les gameObject
        doodler = new Doodler( getWidth()/2 - 31, 190, 62, 60);//on créé le doodler
        //loadDefaultImage();//on charge la grande image une bonne fois pour toute
        generatePlatforms();
        
        System.out.println("la largeur du téléphone: " + getWidth());
        System.out.println("la hauteur du téléphone: " + getHeight());
    }
    
    public void updateGame(){//la méthode chargé de ma mise à jour du jeu
        
        if(doodler.getY() > getHeight()){//si le doodler descends en deça de la ligne on arrête le jeu
            running = false;
        }
        //on met à jour le rendu du jeu
        repaint();//on remet à jour le rendu du jeu
        //System.out.println("espcace entre les plateforms: " + spaceBetweenPlatform);
        
        //mettre à jour
        doodler.moveDown();//faire descendre le doodler
        /*if(doodler.getY() >= 320 - doodler.getHeight()){//le faire jump dans certaines conditions
            doodler.jump();
        }*/
        if(doodler.getX() < 0){
            doodler.putRight();
        }
        if(doodler.getX() > 240 - doodler.getWidth()){
            doodler.putLeft();
        }
        if(moveRight){
            doodler.moveHorizontal(5);
        }
        if(moveLeft){
            doodler.moveHorizontal(-5);
        }
        
        //gestion des collisions
        if(doodler.getVelocityY() > 0){//quand cette valeur est positive cela veut dire que le doodler redescent il peut donc rebondir
            for(int i = 0; i < platformNumber; i++){
                if(doodler.intersect(platforms[i])){
                    doodler.jump();
                    break;//on arrête complètement la boucle
                }
            }
        }
        
        slidePlatform();//faire coulisser les plateformes
        
        //maintenant
        if((score - pas) > 1000){//pas de 1000 points réalises on augmente l'espace entre les éléments
            if(spaceBetweenPlatform < maxSpaceBetweenPlatform)
                spaceBetweenPlatform += 5;
            pas = score;//pas recoit la valeur de score
        } 
    }
    
    protected void paint(Graphics graphics){//surcharge de la méthode de dessin du jeu
        
        //on commence toujours par peindre le jeu avec l'arrière plan
        if(backgroundImage != null){//l'image d'arrière plan n'est pas null alors dessinons le
            graphics.drawImage(backgroundImage, 0, 0, Graphics.LEFT | Graphics.TOP);
        }
        //on dessine maintenant les éléments
       
        for(int i = 0; i < platformNumber; i++){
            //graphics.drawImage(getImageRegion(0, 0, 62, 18), platforms[i].getX(), platforms[i].getY(), Graphics.LEFT | Graphics.TOP);
            graphics.drawImage(greenPlatform, platforms[i].getX(), platforms[i].getY(), Graphics.LEFT | Graphics.TOP);
        }
        
        graphics.drawImage(doodler.getImage(), doodler.getX(), doodler.getY(), Graphics.LEFT | Graphics.TOP);
        
        //on dessine le score du jeu
        graphics.setFont(graphics.getFont());//on définit d'abord la police de base du jeu
        graphics.drawString("Score: " + score, 5, 0, Graphics.TOP | Graphics.LEFT);
        
        if(!running){//si le jeu est gameover
            graphics.drawString("Game Over", 90, 160, Graphics.TOP | Graphics.LEFT);
        }
    }
    
    protected void keyPressed(int keyCode){//surcharge de la méthode d'écoute des évènements
        
        //System.out.println("Vous avez appuyé sur la touche: " + getKeyName(keyCode));//on recupère le nom de la touche qui a été appuyé
        String keyname = getKeyName(keyCode);
        if(keyname.equals("SOFT2"))
            running = false;
        switch(getGameAction(keyCode)){
            case RIGHT:
                moveRight = true;
                break;
            case LEFT:
                moveLeft = true;
                break;
        }
    }
    
    protected void keyReleased(int keyCode){//surcharge de la méthode d'écoute des évènements
        
        //System.out.println("Vous avez relaché sur la touche: " + getKeyName(keyCode));//on recupère le nom de la touche qui a été appuyé
        switch(getGameAction(keyCode)){
            case RIGHT:
                moveRight = false;
                break;
            case LEFT:
                moveLeft = false;
                break;
        }
    }
    
    public void saveGameData(){//la méthode qui se charge de sauvegarder les données à la fin du jeu
        
    }
    
    public boolean getRunning(){//retourne l'état actuel du jeu
        return running;
    }
    
    public void generatePlatforms(){//méthode chargé d'initialiser les plateforms
        //platforms[0] = new GreenPlatform(0, 320 - 18, 62, 18);
        platforms[0] = new GreenPlatform(getWidth() / 2 - 31, 280, 57, 15);
        for(int i = 1; i < platformNumber ; i++){
            int randomX = Math.abs(random.nextInt()) % 200;
            //platforms[i] = new GreenPlatform(randomX, platforms[i-1].getY() - spaceBetweenPlatform, 62, 18);
            platforms[i] = new GreenPlatform(randomX, platforms[i-1].getY() - spaceBetweenPlatform, 57, 15);
        }
    }
    
     public Image getImageRegion(int x, int y, int width, int height){//cette fonction retourne une partie de la grande image
        
        Image imageToReturn = Image.createImage(width, height);//on crée la portion d'image qui sera utilisé
        if( x + width > allPlatform.getWidth() || y + height > allPlatform.getHeight()){
            System.out.println("pas possible d'extraire l'image car on sort de la limite");
        }
        else{
            imageToReturn.getGraphics().drawImage(allPlatform, -x, -y, Graphics.TOP | Graphics.LEFT);
        }
        return imageToReturn;
    }
    
    public  boolean loadDefaultImage(){
        try{
            allPlatform = Image.createImage("/doodle_jump/default.png");//on charge l'image globale de tout le jeu
        }
        catch(IOException e){
            System.out.println("Impossible de charger l'image default.png");
        }
        
        if(allPlatform != null){
            return true;
        }
        else {
            return false;
        }
    }
    
    public void slidePlatform(){//méthode qui se charge de faire glisser les plateformes
        
        if(doodler.getY() < slideLine && doodler.getVelocityY() < 0){//si le doodler dépasse la ligne de dépassement et sa vitesse et négative donc il monte vers le haut
            int deltaY = slideLine - doodler.getY();//on calcul ce petit t'écart
            //on va l'appliquer à toutes les plateformes
            for(int i = 0; i < platformNumber; i++){
                platforms[i].setY(deltaY);//toutes les plateformes vont coulisses
            }
            
            //et à la fin on remet le doodler juste sous la ligne de dépassement
            doodler.setY(slideLine - doodler.getY());//astuce pour placer le doodler sous la ligne de dépassement
            
            //maintenant si une plateforme sors du cadre
            for(int i = 0; i < platformNumber; i++){
                if(platforms[i].getY() > getHeight()){
                    platforms[i].setY(platforms[minPlatformHeightIndice()].getY() - spaceBetweenPlatform - platforms[i].getY());
                }
            }
            
            score += deltaY;//on augmente le score
        }
    }
    
    public int minPlatformHeightIndice(){//retourne la valeur minimale du 
        
        int indice = 0; 
        int min = platforms[0].getY();
        for(int i = 1; i < platformNumber; i++){
            if(platforms[i].getY() < min){
                indice = i;
                min = platforms[i].getY();
            }
        }
        
        return indice;
    }
}
