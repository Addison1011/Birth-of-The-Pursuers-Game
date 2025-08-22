/*     */ package Entity;
/*     */ 
/*     */ import World.Tile;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlobAI
/*     */   extends EntityAI
/*     */ {
/*     */   private StuffFactory stuffFactory;
/*     */   private int multiplyCount;
/*     */   
/*     */   public BlobAI(Entity entity, StuffFactory stuffFactory) {
/*  18 */     super(entity);
/*     */     
/*  20 */     this.stuffFactory = stuffFactory;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onEnter(int x, int y, Tile tile) {
/*  42 */     int randomlyDig = (int)(Math.random() * 100.0D + 1.0D);
/*  43 */     if (tile.isDoor() || tile.isKey()) {
/*     */       
/*  45 */       this.entity.getWorld().addAtEmptyLocation(this.entity);
/*  46 */       this.entity.getWorld().removeEntity(this.entity);
/*     */     }
/*  48 */     else if (tile.isGround()) {
/*     */       
/*  50 */       this.entity.setXLocation(x);
/*  51 */       this.entity.setYLocation(y);
/*     */     }
/*  53 */     else if (randomlyDig < 25 && tile.isDiggable()) {
/*     */       
/*  55 */       this.entity.dig(x, y);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onUpdate() {
/*  61 */     wander();
/*  62 */     createPursuer();
/*  63 */     divideBlob();
/*     */   }
/*     */ 
/*     */   
/*     */   public void createBlob() {
/*  68 */     int x = this.entity.getXLocation() + (int)(Math.random() * 4.0D + 1.0D);
/*  69 */     int y = this.entity.getYLocation() + (int)(Math.random() * 4.0D + 1.0D);
/*     */     
/*  71 */     if (!this.entity.canEnter(x, y)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  76 */     Entity child = this.stuffFactory.newBlob();
/*  77 */     child.setXLocation(x);
/*  78 */     child.setYLocation(y);
/*     */   }
/*     */ 
/*     */   
/*     */   private void divideBlob() {
/*  83 */     if (this.stuffFactory.getCurrentBlobWorldCount() < this.stuffFactory.getMaxBlobWorldCount())
/*     */     {
/*  85 */       if (this.multiplyCount < 2 && (int)(Math.random() * 100.0D + 1.0D) < 6) {
/*     */         
/*  87 */         this.entity.doAction("multiply", new Object[0]);
/*  88 */         int multiplier = (int)(Math.random() * 2.0D + 2.0D);
/*     */         
/*  90 */         for (int i = 1; i <= multiplier; i++)
/*     */         {
/*  92 */           createBlob();
/*     */         }
/*     */ 
/*     */         
/*  96 */         this.multiplyCount++;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void createPursuer() {
/* 103 */     int x = this.entity.getXLocation() + (int)(Math.random() * 4.0D + 1.0D);
/* 104 */     int y = this.entity.getYLocation() + (int)(Math.random() * 4.0D + 1.0D);
/* 105 */     if (this.stuffFactory.getMaxPursuerWorldCount() > this.stuffFactory.getCurrentPursuerWorldCount())
/*     */     {
/* 107 */       if ((int)(Math.random() * 100.0D + 1.0D) < 2) {
/*     */         
/* 109 */         Entity child = this.stuffFactory.newPursuer();
/* 110 */         child.setXLocation(x);
/* 111 */         child.setYLocation(y);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void wander() {
/* 118 */     int moveDirection = (int)(Math.random() * 5.0D + 0.0D);
/* 119 */     switch (moveDirection) {
/*     */       
/*     */       case 0:
/* 122 */         this.entity.moveBy(1, 0);
/*     */         break;
/*     */       
/*     */       case 1:
/* 126 */         this.entity.moveBy(-1, 0);
/*     */         break;
/*     */       
/*     */       case 2:
/* 130 */         this.entity.moveBy(0, 1);
/*     */         break;
/*     */       
/*     */       case 3:
/* 134 */         this.entity.moveBy(0, -1);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\BlobAI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */