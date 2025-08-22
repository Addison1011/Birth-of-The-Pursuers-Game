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
/*    */ 
/*    */ public class WinScreen
/*    */   implements Screen
/*    */ {
/*    */   public void displayOutput(AsciiPanel terminal) {
/* 16 */     terminal.writeCenter("__   __             _    _ _       ", 4, AsciiPanel.brightGreen);
/* 17 */     terminal.writeCenter("\\ \\ / /            | |  | (_)      ", 5, AsciiPanel.brightGreen);
/* 18 */     terminal.writeCenter(" \\ V /___  _   _   | |  | |_ _ __  ", 6, AsciiPanel.brightGreen);
/* 19 */     terminal.writeCenter("  \\ // _ \\| | | |  | |/\\| | | '_ \\ ", 7, AsciiPanel.brightGreen);
/* 20 */     terminal.writeCenter("  | | (_) | |_| |  \\  /\\  / | | | |", 8, AsciiPanel.brightGreen);
/* 21 */     terminal.writeCenter("  \\_/\\___/ \\__,_|   \\/  \\/|_|_| |_|", 9, AsciiPanel.brightGreen);
/* 22 */     terminal.writeCenter("Press R to Re-Play", 13, AsciiPanel.brightGreen);
/* 23 */     terminal.writeCenter("Press Escape to go to the Main Menu", 14, AsciiPanel.brightGreen);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Screen respondToUserInput(KeyEvent key) {
/* 29 */     switch (key.getKeyCode()) {
/*    */       
/*    */       case 27:
/* 32 */         return new StartScreen();
/*    */       
/*    */       case 82:
/* 35 */         return new PlayScreen();
/*    */     } 
/*    */     
/* 38 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\WinScreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */