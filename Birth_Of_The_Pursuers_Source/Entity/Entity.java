/*     */ package Entity;
/*     */ 
/*     */ import World.Tile;
/*     */ import World.World;
/*     */ import java.awt.Color;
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
/*     */ public class Entity
/*     */ {
/*     */   private World world;
/*     */   private int x;
/*     */   private int y;
/*     */   private Color color;
/*     */   private char symbol;
/*     */   private EntityAI entityAI;
/*     */   private int maxHp;
/*     */   private boolean hasKey;
/*     */   private boolean isDoorOpen;
/*     */   private int hp;
/*     */   private int attackDamage;
/*     */   private int defenseValue;
/*     */   private char playerSymbol;
/*     */   
/*     */   public Entity(World world, char symbol, Color color, int maxHp, int attackDamage, int defenseValue) {
/*  35 */     this.playerSymbol = '@';
/*  36 */     this.world = world;
/*  37 */     this.hasKey = false;
/*  38 */     this.isDoorOpen = false;
/*  39 */     this.symbol = symbol;
/*  40 */     this.color = color;
/*  41 */     this.maxHp = maxHp;
/*  42 */     this.hp = maxHp;
/*  43 */     this.attackDamage = attackDamage;
/*  44 */     this.defenseValue = defenseValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAttackDamage() {
/*  49 */     return this.attackDamage;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefenseValue() {
/*  54 */     return this.defenseValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsDoorOpen(boolean isDoorOpen) {
/*  59 */     this.isDoorOpen = isDoorOpen;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHasKey(boolean hasKey) {
/*  64 */     this.hasKey = hasKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsDoorOpen() {
/*  69 */     return this.isDoorOpen;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getHasKey() {
/*  74 */     return this.hasKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHp() {
/*  79 */     return this.maxHp;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHp() {
/*  84 */     return this.hp;
/*     */   }
/*     */ 
/*     */   
/*     */   public char getSymbol() {
/*  89 */     return this.symbol;
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getColor() {
/*  94 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   public World getWorld() {
/*  99 */     return this.world;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXLocation() {
/* 104 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYLocation() {
/* 109 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setXLocation(int xLocation) {
/* 114 */     this.x = xLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setYLocation(int yLocation) {
/* 119 */     this.y = yLocation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEntityAI(EntityAI entityAI) {
/* 124 */     this.entityAI = entityAI;
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveBy(int moveX, int moveY) {
/* 129 */     Entity other = this.world.getEntityAt(this.x + moveX, this.y + moveY);
/*     */     
/* 131 */     if (other == null) {
/*     */       
/* 133 */       this.entityAI.onEnter(this.x + moveX, this.y + moveY, this.world.getTileAt(this.x + moveX, this.y + moveY));
/*     */     }
/*     */     else {
/*     */       
/* 137 */       defaultAttack(other);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void defaultAttack(Entity other) {
/* 145 */     if (this.entityAI instanceof PlayerAI) {
/*     */       
/* 147 */       int damage = Math.max(0, this.attackDamage - other.getDefenseValue());
/* 148 */       damage = (int)(Math.random() * damage) + 1;
/*     */       
/* 150 */       notify(String.format("You attack the '%s' for %d damage.", new Object[] { Character.valueOf(other.symbol), Integer.valueOf(damage) }), new Object[0]);
/* 151 */       other.modifyHP(-damage);
/*     */     }
/* 153 */     else if (other.symbol == '\002') {
/*     */       
/* 155 */       int damage = Math.max(0, getAttackDamage() - other.getDefenseValue());
/* 156 */       damage = (int)(Math.random() * damage) + 1;
/*     */       
/* 158 */       other.notify(String.format("The '%s' attacks you for %d damage.", new Object[] { Character.valueOf(this.symbol), Integer.valueOf(damage) }), new Object[0]);
/* 159 */       other.modifyHP(-damage);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void modifyHP(int amount) {
/* 165 */     this.hp += amount;
/* 166 */     if (this.hp <= 0) {
/*     */ 
/*     */       
/* 169 */       this.world.setTileAt(this.x, this.y, Tile.TOMB);
/* 170 */       this.world.removeEntity(this);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dig(int worldX, int worldY) {
/* 177 */     doAction("dig", new Object[0]);
/* 178 */     this.world.dig(worldX, worldY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 184 */     this.entityAI.onUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canEnter(int worldX, int worldY) {
/* 189 */     return (this.world.getTileAt(worldX, worldY).isGround() && this.world.getEntityAt(worldX, worldY) == null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void notify(String message, Object... params) {
/* 194 */     this.entityAI.onNotify(message);
/*     */   }
/*     */ 
/*     */   
/*     */   public void doAction(String message, Object... params) {
/* 199 */     int radius = 9;
/* 200 */     for (int otherX = -radius; otherX < radius + 1; otherX++) {
/*     */       
/* 202 */       for (int otherY = -radius; otherY < radius + 1; otherY++) {
/*     */         
/* 204 */         if (otherX * otherX + otherY * otherY <= radius * radius) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 209 */           Entity other = this.world.getEntityAt(this.x + otherX, this.y + otherY);
/*     */           
/* 211 */           if (other != null)
/*     */           {
/*     */ 
/*     */ 
/*     */             
/* 216 */             if (other == this) {
/*     */               
/* 218 */               other.notify("You " + message + ".", params);
/*     */             }
/*     */             else {
/*     */               
/* 222 */               other.notify(String.format("The '%s' %s.", new Object[] { Character.valueOf(this.symbol), message, params }), new Object[0]);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\Entity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */