/*    */ package World;
/*    */ 
/*    */ import asciiPanel.AsciiPanel;
/*    */ import java.awt.Color;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Tile
/*    */ {
/* 12 */   FLOOR('ú', new Color(52, 43, 35)),
/* 13 */   WALL('²', new Color(147, 96, 74)),
/* 14 */   DOOR('Û', new Color(255, 222, 162)),
/* 15 */   KEY('Õ', new Color(255, 250, 86)),
/* 16 */   TOMB('ñ', new Color(245, 255, 245)),
/* 17 */   BOUNDS('x', AsciiPanel.brightBlack);
/*    */   private char symbol;
/*    */   private Color color;
/*    */   
/*    */   public char getSymbol() {
/* 22 */     return this.symbol;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Color getColor() {
/* 28 */     return this.color;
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
/*    */   public boolean isDiggable() {
/* 41 */     return (this == WALL);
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
/*    */   public boolean isGround() {
/* 53 */     return (this != WALL && this != BOUNDS);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isKey() {
/* 58 */     return (this == KEY);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isDoor() {
/* 63 */     return (this == DOOR);
/*    */   }
/*    */ 
/*    */   
/*    */   Tile(char symbol, Color color) {
/* 68 */     this.symbol = symbol;
/* 69 */     this.color = color;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\World\Tile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */