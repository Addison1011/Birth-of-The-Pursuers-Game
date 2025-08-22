/*     */ package Screens;
/*     */ 
/*     */ import Entity.Entity;
/*     */ import Entity.StuffFactory;
/*     */ import World.World;
/*     */ import World.WorldBuilder;
/*     */ import asciiPanel.AsciiPanel;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayScreen
/*     */   implements Screen
/*     */ {
/*     */   private World world;
/*     */   private int screenWidth;
/*     */   private int screenHeight;
/*     */   private Entity player;
/*     */   private int blobStartCount;
/*     */   private ArrayList<String> messages;
/*     */   
/*     */   public PlayScreen() {
/*  30 */     this.blobStartCount = 5;
/*  31 */     this.screenWidth = 80;
/*  32 */     this.screenHeight = 24;
/*  33 */     this.messages = new ArrayList<>();
/*  34 */     createWorld(18);
/*  35 */     StuffFactory stuffFactory = new StuffFactory(this.world);
/*  36 */     createEntities(stuffFactory);
/*     */   }
/*     */ 
/*     */   
/*     */   private void createEntities(StuffFactory stuffFactory) {
/*  41 */     this.player = stuffFactory.newPlayer(this.messages);
/*     */     
/*  43 */     for (int i = 0; i < this.blobStartCount; i++)
/*     */     {
/*  45 */       stuffFactory.newBlob();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void createWorld(int smoothingAmount) {
/*  51 */     this.world = (new WorldBuilder(200, 200)).makeCaves(smoothingAmount).buildWorld();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getScrollX() {
/*  57 */     return Math.max(0, Math.min(this.player.getXLocation() - this.screenWidth / 2, this.world.getWorldWidth() - this.screenWidth));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getScrollY() {
/*  62 */     return Math.max(0, Math.min(this.player.getYLocation() - this.screenHeight / 2, this.world.getWorldHeight() - this.screenHeight));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void displayTiles(AsciiPanel terminal, int left, int top) {
/*  69 */     for (int x = 0; x < this.screenWidth; x++) {
/*     */       
/*  71 */       for (int y = 0; y < this.screenHeight; y++) {
/*     */         
/*  73 */         int xWorldLocation = x + left;
/*  74 */         int yWorldLocation = y + top;
/*  75 */         terminal.write(this.world.getSymbolAt(xWorldLocation, yWorldLocation), x, y, this.world.getColorAt(xWorldLocation, yWorldLocation));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  80 */     for (Entity entity : this.world.getEntities()) {
/*     */       
/*  82 */       if (entity.getXLocation() >= left && entity.getXLocation() < left + this.screenWidth && entity.getYLocation() >= top && entity.getYLocation() < top + this.screenHeight)
/*     */       {
/*  84 */         terminal.write(entity.getSymbol(), entity.getXLocation() - left, entity.getYLocation() - top, entity.getColor());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayOutput(AsciiPanel terminal) {
/*  93 */     int left = getScrollX();
/*  94 */     int top = getScrollY();
/*     */     
/*  96 */     displayTiles(terminal, left, top);
/*  97 */     displayMessages(terminal, this.messages);
/*  98 */     String stats = String.format(" %3d/%3d hp", new Object[] { Integer.valueOf(this.player.getHp()), Integer.valueOf(this.player.getMaxHp()) });
/*  99 */     terminal.write(stats, 1, 23);
/*     */   }
/*     */ 
/*     */   
/*     */   private void displayMessages(AsciiPanel terminal, ArrayList<String> messages) {
/* 104 */     int top = this.screenHeight - messages.size();
/* 105 */     for (int i = 0; i < messages.size(); i++)
/*     */     {
/* 107 */       terminal.writeCenter(messages.get(i), top + i);
/*     */     }
/*     */     
/* 110 */     messages.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Screen respondToUserInput(KeyEvent key) {
/* 116 */     switch (key.getKeyCode()) {
/*     */       
/*     */       case 65:
/* 119 */         this.player.moveBy(-1, 0);
/*     */         break;
/*     */       
/*     */       case 68:
/* 123 */         this.player.moveBy(1, 0);
/*     */         break;
/*     */       
/*     */       case 87:
/* 127 */         this.player.moveBy(0, -1);
/*     */         break;
/*     */       
/*     */       case 83:
/* 131 */         this.player.moveBy(0, 1);
/*     */         break;
/*     */       
/*     */       case 32:
/* 135 */         return new PlayScreen();
/*     */     } 
/*     */ 
/*     */     
/* 139 */     if (this.player.getIsDoorOpen())
/*     */     {
/* 141 */       return new WinScreen();
/*     */     }
/* 143 */     if (this.player.getHp() <= 0)
/*     */     {
/* 145 */       return new LoseScreen();
/*     */     }
/* 147 */     this.world.update();
/*     */     
/* 149 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\PlayScreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */