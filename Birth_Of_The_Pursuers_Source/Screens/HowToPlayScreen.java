/*    */ package Screens;
/*    */ 
/*    */ import asciiPanel.AsciiPanel;
/*    */ import java.awt.Color;
/*    */ import java.awt.event.KeyEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HowToPlayScreen
/*    */   implements Screen
/*    */ {
/*    */   public void displayOutput(AsciiPanel terminal) {
/* 16 */     terminal.writeCenter(" _   _                  _          ______ _             ", 0, AsciiPanel.brightGreen);
/* 17 */     terminal.writeCenter("| | | |                | |         | ___ \\ |            ", 1, AsciiPanel.brightGreen);
/* 18 */     terminal.writeCenter("| |_| | _____      __  | |_ ___    | |_/ / | __ _ _   _ ", 2, AsciiPanel.brightGreen);
/* 19 */     terminal.writeCenter("|  _  |/ _ \\ \\ /\\ / /  | __/ _ \\   |  __/| |/ _` | | | |", 3, AsciiPanel.brightGreen);
/* 20 */     terminal.writeCenter("| | | | (_) \\ V  V /   | || (_) |  | |   | | (_| | |_| |", 4, AsciiPanel.brightGreen);
/* 21 */     terminal.writeCenter("\\_| |_/\\___/ \\_/\\_/     \\__\\___/   \\_|   |_|\\__,_|\\__, |", 5, AsciiPanel.brightGreen);
/* 22 */     terminal.writeCenter("                                                   __/ |", 6, AsciiPanel.brightGreen);
/* 23 */     terminal.writeCenter("                                                  |___/ ", 7, AsciiPanel.brightGreen);
/* 24 */     terminal.write('Û', 12, 10, new Color(255, 222, 162));
/* 25 */     terminal.write("- Door", 14, 10, AsciiPanel.brightGreen);
/*    */     
/* 27 */     terminal.write('Õ', 12, 12, new Color(255, 250, 86));
/* 28 */     terminal.write("- Key", 14, 12, AsciiPanel.brightGreen);
/*    */     
/* 30 */     terminal.write('ñ', 12, 14, new Color(245, 255, 245));
/* 31 */     terminal.write("- Tombstone", 14, 14, AsciiPanel.brightGreen);
/*    */     
/* 33 */     terminal.write('\002', 12, 16, new Color(247, 246, 241));
/* 34 */     terminal.write("- Player", 14, 16, AsciiPanel.brightGreen);
/*    */     
/* 36 */     terminal.write('\017', 12, 18, new Color(69, 135, 42));
/* 37 */     terminal.write('ê', 14, 18, new Color(255, 3, 0));
/* 38 */     terminal.write("- Enemies", 16, 18, AsciiPanel.brightGreen);
/*    */     
/* 40 */     terminal.write("Objective -", 30, 8, AsciiPanel.brightGreen);
/* 41 */     terminal.write("Find the key to unlock the door.", 30, 10, AsciiPanel.brightGreen);
/* 42 */     terminal.write("If you die, you lose", 30, 11, AsciiPanel.brightGreen);
/* 43 */     terminal.write("If you unlock the door with the key, you win.", 30, 12, AsciiPanel.brightGreen);
/*    */ 
/*    */     
/* 46 */     terminal.write("Controls -", 30, 14, AsciiPanel.brightGreen);
/* 47 */     terminal.write("W - Move Up", 30, 15, AsciiPanel.brightGreen);
/* 48 */     terminal.write("A - Move Left", 30, 16, AsciiPanel.brightGreen);
/* 49 */     terminal.write("S - Move Down", 30, 17, AsciiPanel.brightGreen);
/* 50 */     terminal.write("D - Move Right", 30, 18, AsciiPanel.brightGreen);
/* 51 */     terminal.write("Attack by walking into the enemy", 30, 19, AsciiPanel.brightGreen);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     terminal.writeCenter("Press Escape to go back to the Main Menu", 23, AsciiPanel.brightGreen);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Screen respondToUserInput(KeyEvent key) {
/* 62 */     switch (key.getKeyCode()) {
/*    */       
/*    */       case 27:
/* 65 */         return new StartScreen();
/*    */     } 
/*    */     
/* 68 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\HowToPlayScreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */