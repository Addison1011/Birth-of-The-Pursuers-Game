/*    */ package Entity;
/*    */ 
/*    */ import World.World;
/*    */ import java.awt.Color;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StuffFactory
/*    */ {
/*    */   private World world;
/*    */   private Entity player;
/*    */   private PlayerAI playerAI;
/*    */   private int maxBlobWorldCount;
/*    */   private int maxPursuerWorldCount;
/*    */   private int currentBlobWorldCount;
/*    */   private int currentPursuerWorldCount;
/*    */   
/*    */   public StuffFactory(World world) {
/* 25 */     this.world = world;
/* 26 */     this.maxBlobWorldCount = 200;
/* 27 */     this.maxPursuerWorldCount = 12;
/* 28 */     this.currentBlobWorldCount = 0;
/* 29 */     this.currentPursuerWorldCount = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public Entity newPlayer(List<String> messages) {
/* 34 */     this.player = new Entity(this.world, '\002', new Color(247, 246, 241), 100, 4, 2);
/* 35 */     this.world.addAtEmptyLocation(this.player);
/* 36 */     this.playerAI = new PlayerAI(this.player, messages);
/* 37 */     return this.player;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Entity newBlob() {
/* 44 */     Entity blob = new Entity(this.world, '\017', new Color(69, 135, 42), 15, 12, 0);
/* 45 */     this.world.addAtEmptyLocation(blob);
/* 46 */     new BlobAI(blob, this);
/*    */     
/* 48 */     this.currentBlobWorldCount++;
/* 49 */     return blob;
/*    */   }
/*    */ 
/*    */   
/*    */   public Entity newPursuer() {
/* 54 */     Entity pursuer = new Entity(this.world, 'ê', new Color(255, 3, 0), 25, 7, 1);
/* 55 */     this.world.addAtEmptyLocation(pursuer);
/* 56 */     new PursuerAI(pursuer, this.player, this);
/*    */     
/* 58 */     this.currentPursuerWorldCount++;
/* 59 */     return pursuer;
/*    */   }
/*    */ 
/*    */   
/*    */   public PlayerAI getPlayerAI() {
/* 64 */     return this.playerAI;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxBlobWorldCount() {
/* 69 */     return this.maxBlobWorldCount;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrentBlobWorldCount() {
/* 74 */     return this.currentBlobWorldCount;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrentPursuerWorldCount() {
/* 79 */     return this.currentPursuerWorldCount;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxPursuerWorldCount() {
/* 84 */     return this.maxPursuerWorldCount;
/*    */   }
/*    */ 
/*    */   
/*    */   public World getWorld() {
/* 89 */     return this.world;
/*    */   }
/*    */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\StuffFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */