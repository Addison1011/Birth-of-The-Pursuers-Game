/*    */ package Screens;
/*    */ 
/*    */ import asciiPanel.AsciiPanel;
/*    */ import java.awt.event.KeyEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LoseScreen
/*    */   implements Screen
/*    */ {
/*    */   public void displayOutput(AsciiPanel terminal) {
/* 15 */     terminal.writeCenter("__   __             _                    ", 4, AsciiPanel.brightGreen);
/* 16 */     terminal.writeCenter("\\ \\ / /            | |                   ", 5, AsciiPanel.brightGreen);
/* 17 */     terminal.writeCenter(" \\ V /___  _   _   | |     ___  ___  ___ ", 6, AsciiPanel.brightGreen);
/* 18 */     terminal.writeCenter("  \\ // _ \\| | | |  | |    / _ \\/ __|/ _ \\", 7, AsciiPanel.brightGreen);
/* 19 */     terminal.writeCenter("  | | (_) | |_| |  | |___| (_) \\__ \\  __/", 8, AsciiPanel.brightGreen);
/* 20 */     terminal.writeCenter("  \\_/\\___/ \\__,_|  \\_____/\\___/|___/\\___|", 9, AsciiPanel.brightGreen);
/* 21 */     terminal.writeCenter("Press R to Restart", 13, AsciiPanel.brightGreen);
/* 22 */     terminal.writeCenter("Press Escape to go to the Main Menu", 14, AsciiPanel.brightGreen);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Screen respondToUserInput(KeyEvent key) {
/* 28 */     switch (key.getKeyCode()) {
/*    */       
/*    */       case 27:
/* 31 */         return new StartScreen();
/*    */       
/*    */       case 82:
/* 34 */         return new PlayScreen();
/*    */     } 
/*    */     
/* 37 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\LoseScreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */