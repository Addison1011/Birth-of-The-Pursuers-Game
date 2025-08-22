/*     */ package MainApp;
/*     */ 
/*     */ import Screens.Screen;
/*     */ import Screens.StartScreen;
/*     */ import asciiPanel.AsciiPanel;
/*     */ import java.awt.Component;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.awt.event.KeyListener;
/*     */ import javax.swing.JFrame;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RogueLikeGame
/*     */   extends JFrame
/*     */   implements KeyListener
/*     */ {
/*     */   private AsciiPanel terminal;
/*     */   private Screen screen;
/*     */   
/*     */   public RogueLikeGame() {
/*  71 */     this.terminal = new AsciiPanel();
/*  72 */     add((Component)this.terminal);
/*  73 */     pack();
/*     */     
/*  75 */     this.screen = (Screen)new StartScreen();
/*  76 */     addKeyListener(this);
/*  77 */     repaint();
/*     */   }
/*     */ 
/*     */   
/*     */   public void repaint() {
/*  82 */     this.terminal.clear();
/*  83 */     this.screen.displayOutput(this.terminal);
/*  84 */     super.repaint();
/*     */   }
/*     */ 
/*     */   
/*     */   public void keyPressed(KeyEvent e) {
/*  89 */     this.screen = this.screen.respondToUserInput(e);
/*  90 */     repaint();
/*     */   }
/*     */ 
/*     */   
/*     */   public void keyReleased(KeyEvent e) {}
/*     */   
/*     */   public void keyTyped(KeyEvent e) {}
/*     */   
/*     */   public static void main(String[] args) {
/*  99 */     RogueLikeGame app = new RogueLikeGame();
/* 100 */     app.setDefaultCloseOperation(3);
/* 101 */     app.setVisible(true);
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\MainApp\RogueLikeGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */