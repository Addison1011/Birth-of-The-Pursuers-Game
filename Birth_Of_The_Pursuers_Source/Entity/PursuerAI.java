/*     */ package Entity;
/*     */ 
/*     */ import World.Tile;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PursuerAI
/*     */   extends EntityAI
/*     */ {
/*     */   private StuffFactory stuffFactory;
/*     */   private Entity pursuer;
/*     */   private Entity targetEntity;
/*     */   private int xDistanceToTarget;
/*     */   private int yDistanceToTarget;
/*     */   private int shortestPath;
/*     */   private int updateCount;
/*     */   int numberOfUpdatesBeforeMoving;
/*     */   
/*     */   public PursuerAI(Entity entity, Entity targetEntity, StuffFactory stuffFactory) {
/*  20 */     super(entity);
/*  21 */     this.numberOfUpdatesBeforeMoving = 2;
/*  22 */     this.updateCount = 0;
/*  23 */     this.pursuer = entity;
/*  24 */     this.targetEntity = targetEntity;
/*  25 */     this.stuffFactory = stuffFactory;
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
/*     */   public void onEnter(int x, int y, Tile tile) {
/*  46 */     if (tile.isDoor() || tile.isKey()) {
/*     */       
/*  48 */       this.entity.getWorld().addAtEmptyLocation(this.entity);
/*  49 */       this.entity.getWorld().removeEntity(this.entity);
/*     */     }
/*  51 */     else if (tile.isGround()) {
/*     */       
/*  53 */       this.entity.setXLocation(x);
/*  54 */       this.entity.setYLocation(y);
/*     */     }
/*  56 */     else if (tile.isDiggable()) {
/*     */       
/*  58 */       this.entity.dig(x, y);
/*  59 */       this.entity.setXLocation(x);
/*  60 */       this.entity.setYLocation(y);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onUpdate() {
/*  66 */     this.xDistanceToTarget = Math.abs(this.targetEntity.getXLocation() - this.pursuer.getXLocation());
/*  67 */     this.yDistanceToTarget = Math.abs(this.targetEntity.getYLocation() - this.pursuer.getYLocation());
/*  68 */     this.shortestPath = Math.min(this.xDistanceToTarget, this.yDistanceToTarget);
/*  69 */     pursueTarget();
/*  70 */     this.updateCount++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pursueTarget() {
/*  79 */     if (this.xDistanceToTarget == this.shortestPath) {
/*     */       
/*  81 */       moveToTargetXLocation();
/*     */     }
/*  83 */     else if (this.yDistanceToTarget == this.shortestPath) {
/*     */       
/*  85 */       moveToTargetYLocation();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void moveToTargetYLocation() {
/*  91 */     if (this.yDistanceToTarget == 0) {
/*     */       
/*  93 */       if (this.pursuer.getXLocation() >= this.targetEntity.getXLocation())
/*     */       {
/*  95 */         moveByAfterUpdates(-1, 0);
/*     */       
/*     */       }
/*  98 */       else if (this.pursuer.getXLocation() <= this.targetEntity.getXLocation())
/*     */       {
/* 100 */         moveByAfterUpdates(1, 0);
/*     */       }
/*     */     
/*     */     }
/* 104 */     else if (this.pursuer.getYLocation() >= this.targetEntity.getYLocation()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 110 */       moveByAfterUpdates(0, -1);
/* 111 */       this.pursuer.moveBy(0, -1);
/*     */     }
/* 113 */     else if (this.pursuer.getYLocation() <= this.targetEntity.getYLocation()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 119 */       moveByAfterUpdates(0, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void moveToTargetXLocation() {
/* 126 */     if (this.xDistanceToTarget == 0) {
/*     */       
/* 128 */       if (this.pursuer.getYLocation() >= this.targetEntity.getYLocation())
/*     */       {
/* 130 */         moveByAfterUpdates(0, -1);
/*     */       
/*     */       }
/* 133 */       else if (this.pursuer.getYLocation() <= this.targetEntity.getYLocation())
/*     */       {
/* 135 */         moveByAfterUpdates(0, -1);
/* 136 */         this.pursuer.moveBy(0, 1);
/*     */       }
/*     */     
/* 139 */     } else if (this.pursuer.getXLocation() >= this.targetEntity.getXLocation()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 145 */       moveByAfterUpdates(-1, 0);
/*     */     
/*     */     }
/* 148 */     else if (this.pursuer.getXLocation() <= this.targetEntity.getXLocation()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 154 */       moveByAfterUpdates(1, 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void moveByAfterUpdates(int moveX, int moveY) {
/* 162 */     if (this.updateCount >= this.numberOfUpdatesBeforeMoving) {
/*     */       
/* 164 */       this.pursuer.moveBy(moveX, moveY);
/* 165 */       this.updateCount = 0;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\PursuerAI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */