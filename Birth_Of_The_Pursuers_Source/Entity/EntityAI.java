/*    */ package Entity;
/*    */ 
/*    */ import World.Tile;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityAI
/*    */ {
/*    */   protected Entity entity;
/*    */   private StuffFactory stuffFactory;
/*    */   
/*    */   public EntityAI(Entity entity) {
/* 16 */     this.entity = entity;
/* 17 */     this.entity.setEntityAI(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onEnter(int x, int y, Tile tile) {
/* 22 */     if (tile.isDoor() || tile.isKey()) {
/*    */       
/* 24 */       this.entity.getWorld().addAtEmptyLocation(this.entity);
/* 25 */       this.entity.getWorld().removeEntity(this.entity);
/*    */     }
/* 27 */     else if (tile.isGround()) {
/*    */       
/* 29 */       this.entity.setXLocation(x);
/* 30 */       this.entity.setYLocation(y);
/*    */     }
/* 32 */     else if (tile.isDiggable()) {
/*    */       
/* 34 */       this.entity.dig(x, y);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void onUpdate() {}
/*    */   
/*    */   public void onNotify(String message) {}
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\EntityAI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */