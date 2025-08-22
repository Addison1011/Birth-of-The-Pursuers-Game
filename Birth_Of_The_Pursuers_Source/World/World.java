/*     */ package World;
/*     */ 
/*     */ import Entity.Entity;
/*     */ import java.awt.Color;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class World
/*     */ {
/*     */   private Tile[][] tiles;
/*     */   private ArrayList<Entity> entities;
/*     */   private int worldWidth;
/*     */   private int worldHeight;
/*     */   
/*     */   public World(Tile[][] tiles) {
/*  18 */     this.tiles = tiles;
/*  19 */     this.worldWidth = tiles.length;
/*  20 */     this.worldHeight = (tiles[0]).length;
/*  21 */     this.entities = new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dig(int x, int y) {
/*  33 */     if (getTileAt(x, y).isDiggable())
/*     */     {
/*  35 */       setTileAt(x, y, Tile.FLOOR);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTileAt(int x, int y, Tile tile) {
/*  41 */     this.tiles[x][y] = tile;
/*     */   }
/*     */ 
/*     */   
/*     */   public ArrayList<Entity> getEntities() {
/*  46 */     return this.entities;
/*     */   }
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
/*     */   public void addAtEmptyLocation(Entity entity) {
/*     */     int x, y;
/*     */     do {
/*  61 */       x = (int)(Math.random() * this.worldWidth);
/*  62 */       y = (int)(Math.random() * this.worldHeight);
/*     */     }
/*  64 */     while (!getTileAt(x, y).isGround() || getEntityAt(x, y) != null);
/*     */     
/*  66 */     entity.setXLocation(x);
/*  67 */     entity.setYLocation(y);
/*  68 */     this.entities.add(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   public Entity getEntityAt(int x, int y) {
/*  73 */     for (Entity entity : this.entities) {
/*     */       
/*  75 */       if (entity.getXLocation() == x && entity.getYLocation() == y)
/*     */       {
/*  77 */         return entity;
/*     */       }
/*     */     } 
/*     */     
/*  81 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeEntity(Entity entity) {
/*  86 */     this.entities.remove(entity);
/*     */   }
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
/*     */   public Tile getTileAt(int xWorldLocation, int yWorldLocation) {
/* 101 */     if (xWorldLocation < 0 || xWorldLocation >= this.worldWidth || yWorldLocation < 0 || yWorldLocation >= this.worldHeight)
/*     */     {
/* 103 */       return Tile.BOUNDS;
/*     */     }
/*     */ 
/*     */     
/* 107 */     return this.tiles[xWorldLocation][yWorldLocation];
/*     */   }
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
/*     */   public char getSymbolAt(int xWorldLocation, int yWorldLocation) {
/* 122 */     return getTileAt(xWorldLocation, yWorldLocation).getSymbol();
/*     */   }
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
/*     */   public Color getColorAt(int xWorldLocation, int yWorldLocation) {
/* 137 */     return getTileAt(xWorldLocation, yWorldLocation).getColor();
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/* 142 */     ArrayList<Entity> toUpdate = new ArrayList<>(this.entities);
/* 143 */     for (Entity entity : toUpdate)
/*     */     {
/* 145 */       entity.update();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWorldWidth() {
/* 153 */     return this.worldWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWorldHeight() {
/* 158 */     return this.worldHeight;
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\World\World.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */