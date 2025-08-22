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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StartScreen
/*    */   implements Screen
/*    */ {
/*    */   public void displayOutput(AsciiPanel terminal) {
/* 24 */     terminal.writeCenter("        ______ _      _   _               ", 0, AsciiPanel.brightGreen);
/* 25 */     terminal.writeCenter("        | ___ (_)    | | | |              ", 1, AsciiPanel.brightGreen);
/* 26 */     terminal.writeCenter("        | |_/ /_ _ __| |_| |__            ", 2, AsciiPanel.brightGreen);
/* 27 */     terminal.writeCenter("        | ___ \\ | '__| __| '_ \\           ", 3, AsciiPanel.brightGreen);
/* 28 */     terminal.writeCenter("        | |_/ / | |  | |_| | | |          ", 4, AsciiPanel.brightGreen);
/* 29 */     terminal.writeCenter("        \\____/|_|_|   \\__|_| |_|          ", 5, AsciiPanel.brightGreen);
/* 30 */     terminal.writeCenter("              __    _   _                 ", 6, AsciiPanel.brightGreen);
/* 31 */     terminal.writeCenter("             / _|  | | | |                ", 7, AsciiPanel.brightGreen);
/* 32 */     terminal.writeCenter("        ___ | |_   | |_| |__   ___        ", 8, AsciiPanel.brightGreen);
/* 33 */     terminal.writeCenter("       / _ \\|  _|  | __| '_ \\ / _ \\       ", 9, AsciiPanel.brightGreen);
/* 34 */     terminal.writeCenter("      | (_) | |    | |_| | | |  __/       ", 10, AsciiPanel.brightGreen);
/* 35 */     terminal.writeCenter("       \\___/|_|     \\__|_| |_|\\___|       ", 11, AsciiPanel.brightGreen);
/* 36 */     terminal.writeCenter(" ______                                   ", 12, AsciiPanel.brightGreen);
/* 37 */     terminal.writeCenter(" | ___ \\                                  ", 13, AsciiPanel.brightGreen);
/* 38 */     terminal.writeCenter(" | |_/ /   _ _ __ ___ _   _  ___ _ __ ___ ", 14, AsciiPanel.brightGreen);
/* 39 */     terminal.writeCenter(" |  __/ | | | '__/ __| | | |/ _ \\ '__/ __|", 15, AsciiPanel.brightGreen);
/* 40 */     terminal.writeCenter(" | |  | |_| | |  \\__ \\ |_| |  __/ |  \\__ \\", 16, AsciiPanel.brightGreen);
/* 41 */     terminal.writeCenter(" \\_|   \\__,_|_|  |___/\\__,_|\\___|_|  |___/", 17, AsciiPanel.brightGreen);
/* 42 */     terminal.writeCenter("Press Enter to Start", 21, AsciiPanel.brightGreen);
/* 43 */     terminal.writeCenter("Press H to Learn How to Play", 22, AsciiPanel.brightGreen);
/* 44 */     terminal.writeCenter("Press Escape to Quit to Desktop", 23, AsciiPanel.brightGreen);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Screen respondToUserInput(KeyEvent key) {
/* 61 */     switch (key.getKeyCode()) {
/*    */       
/*    */       case 10:
/* 64 */         return new PlayScreen();
/*    */       
/*    */       case 72:
/* 67 */         return new HowToPlayScreen();
/*    */       
/*    */       case 27:
/* 70 */         System.exit(0); break;
/*    */     } 
/* 72 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\StartScreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */