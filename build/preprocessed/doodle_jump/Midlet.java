/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package doodle_jump;

import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.*;

/**
 * @author USER
 */
public class Midlet extends MIDlet implements CommandListener{
    
    private Game game;//on crée une nouvelle instance de la classe Game
    private Timer timer;//on aura besoin d'un timer pour la gestion de la boucle du jeu
    private TimerTask timerTask;//la tache qui sera executé à des intervalles de temps regulier
    private Command quit;//commande qui va momentanement nous permetre de quitter le jeu
    
    public Midlet(){//le constructeur de notre classe principale
        
        System.out.println("lancement du constructeur de Midlet");
        game = new Game();//on créé une nouvelle instance de la classe Game
        quit = new Command("Quit", Command.EXIT, 1);
        //game.addCommand(quit);//on ajoute cette commande d'exit à game
        //game.setCommandListener(this);
    }

    public void startApp() {
        
        System.out.println("Lancement de l'application");
        Display.getDisplay(this).setCurrent(game);//définit l'affichage du jeu
        timer = new Timer();//on crée aussi une nouvelle instance de la classe Timer
        timerTask = new TimerTask(){
            public void run(){
                //la tache qui sera constamment executé, la mise à jour du jeu
                game.updateGame();
                
                if(!game.getRunning()){//si running passe à false alors on arrête l'application
                    try{
                        destroyApp(true);
                        notifyDestroyed();
                    }
                    catch(MIDletStateChangeException me){
                        System.out.println("exception caught");
                    }
                }
            }
        };
        timer.schedule(timerTask, 0, 30);//met le jeu à jour toutes les 30 millisecondes
    }
    
    public void pauseApp() {
        
        System.out.println("L'application est mise en pause");
        
    }
    
    public void destroyApp(boolean unconditional) throws MIDletStateChangeException{
        
        System.out.println("L'application est arrêté");
        game.saveGameData();//sans oublier de sauvegarder les données du jeu
        timer.cancel();//toujours arrêter le timer du jeu
    }
    
    public void commandAction(Command command, Displayable displayable){//doit forcement implémenter cette méthode de Command Listerner
        
        try{
            if(command == quit){//si c'est la commande de sortie alors on arrête le jeu
                destroyApp(true);
                notifyDestroyed();
            }

        }
        catch(MIDletStateChangeException me){
            System.out.println("exception caught");
        }
    }
}
