/*     */ package World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WorldBuilder
/*     */ {
/*     */   private int height;
/*     */   private int width;
/*     */   private int xDoorLocation;
/*     */   private int yDoorLocation;
/*     */   private int xKeyLocation;
/*     */   private int yKeyLocation;
/*  15 */   private final int minimumKeyDistanceFromDoor = 75;
/*     */   
/*     */   private Tile[][] tiles;
/*     */   
/*     */   public WorldBuilder(int height, int width) {
/*  20 */     this.height = height;
/*  21 */     this.width = width;
/*  22 */     this.tiles = new Tile[width][height];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXKeyLocation() {
/*  27 */     return this.xKeyLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYKeyLocation() {
/*  32 */     return this.yKeyLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYDoorLocation() {
/*  37 */     return this.yDoorLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXDoorLocation() {
/*  42 */     return this.xDoorLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public World buildWorld() {
/*  47 */     createDoorInWorld();
/*  48 */     createKeyInWorld();
/*  49 */     return new World(this.tiles);
/*     */   }
/*     */ 
/*     */   
/*     */   private WorldBuilder randomizeTiles() {
/*  54 */     for (int x = 0; x < this.width; x++) {
/*     */       
/*  56 */       for (int y = 0; y < this.height; y++) {
/*     */         
/*  58 */         if (Math.random() < 0.5D) {
/*     */           
/*  60 */           this.tiles[x][y] = Tile.FLOOR;
/*     */         }
/*     */         else {
/*     */           
/*  64 */           this.tiles[x][y] = Tile.WALL;
/*     */         } 
/*     */       } 
/*     */     } 
/*  68 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private WorldBuilder createKeyInWorld() {
/*  74 */     int currentKeyDistanceFromDoor = (int)Math.sqrt(Math.pow((this.yDoorLocation - this.yKeyLocation), 2.0D) / Math.pow((this.xDoorLocation - this.xKeyLocation), 2.0D));
/*     */ 
/*     */ 
/*     */     
/*     */     do {
/*  79 */       this.xKeyLocation = (int)(Math.random() * (this.width - 1 - 1) + 1.0D);
/*  80 */       this.yKeyLocation = (int)(Math.random() * (this.height - 1 - 1) + 1.0D);
/*     */       
/*  82 */       currentKeyDistanceFromDoor = (int)Math.sqrt(Math.pow((this.yDoorLocation - this.yKeyLocation), 2.0D) + Math.pow((this.xDoorLocation - this.xKeyLocation), 2.0D));
/*     */ 
/*     */     
/*     */     }
/*  86 */     while (currentKeyDistanceFromDoor < 75);
/*     */     
/*  88 */     this.tiles[this.xKeyLocation][this.yKeyLocation] = Tile.KEY;
/*     */     
/*  90 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   private WorldBuilder createDoorInWorld() {
/*  95 */     this.xDoorLocation = (int)(Math.random() * (this.width - 1 - 1) + 1.0D);
/*  96 */     this.yDoorLocation = (int)(Math.random() * (this.height - 1 - 1) + 1.0D);
/*     */ 
/*     */     
/*  99 */     this.tiles[this.xDoorLocation][this.yDoorLocation] = Tile.DOOR;
/*     */     
/* 101 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   private WorldBuilder smooth(int times) {
/* 106 */     Tile[][] tiles2 = new Tile[this.width][this.height];
/* 107 */     for (int time = 0; time < times; time++) {
/*     */ 
/*     */       
/* 110 */       for (int x = 0; x < this.width; x++) {
/*     */         
/* 112 */         for (int y = 0; y < this.height; y++) {
/*     */           
/* 114 */           int floors = 0;
/* 115 */           int rocks = 0;
/*     */           
/* 117 */           for (int ox = -1; ox < 2; ox++) {
/*     */             
/* 119 */             for (int oy = -1; oy < 2; oy++) {
/*     */               
/* 121 */               if (x + ox >= 0 && x + ox < this.width && y + oy >= 0 && y + oy < this.height)
/*     */               {
/*     */ 
/*     */                 
/* 125 */                 if (this.tiles[x + ox][y + oy] == Tile.FLOOR) {
/* 126 */                   floors++;
/*     */                 } else {
/* 128 */                   rocks++;
/*     */                 }  } 
/*     */             } 
/* 131 */           }  if (floors >= rocks) {
/*     */             
/* 133 */             tiles2[x][y] = Tile.FLOOR;
/*     */           }
/*     */           else {
/*     */             
/* 137 */             tiles2[x][y] = Tile.WALL;
/*     */           } 
/*     */         } 
/*     */       } 
/* 141 */       this.tiles = tiles2;
/*     */     } 
/* 143 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldBuilder makeCaves(int smoothAmount) {
/* 148 */     return randomizeTiles().smooth(smoothAmount);
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\World\WorldBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */