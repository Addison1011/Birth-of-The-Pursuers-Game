/*     */ package Entity;
/*     */ 
/*     */ import World.Tile;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerAI
/*     */   extends EntityAI
/*     */ {
/*     */   private List<String> messages;
/*     */   private boolean hasKey;
/*     */   private boolean isOpen;
/*     */   
/*     */   public PlayerAI(Entity entity, List<String> messages) {
/*  20 */     super(entity);
/*  21 */     this.hasKey = false;
/*  22 */     this.isOpen = false;
/*  23 */     this.messages = messages;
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
/*  45 */     if (tile.isKey()) {
/*     */       
/*  47 */       System.out.println("pick up key");
/*  48 */       this.entity.setXLocation(x);
/*  49 */       this.entity.setYLocation(y);
/*  50 */       this.entity.getWorld().setTileAt(x, y, Tile.FLOOR);
/*  51 */       this.entity.doAction("pick up a key", new Object[0]);
/*  52 */       this.entity.setHasKey(true);
/*  53 */       System.out.println(this.entity.getHasKey());
/*     */     }
/*  55 */     else if (this.entity.getHasKey() && tile.isDoor()) {
/*     */       
/*  57 */       this.entity.setXLocation(x);
/*  58 */       this.entity.setYLocation(y);
/*  59 */       this.entity.setIsDoorOpen(true);
/*     */     }
/*  61 */     else if (!this.entity.getHasKey() && tile.isDoor()) {
/*     */       
/*  63 */       this.entity.setXLocation(x);
/*  64 */       this.entity.setYLocation(y);
/*  65 */       this.entity.doAction("try to open the door. It's locked tight", new Object[0]);
/*     */     }
/*  67 */     else if (tile.isGround()) {
/*     */       
/*  69 */       this.entity.setXLocation(x);
/*  70 */       this.entity.setYLocation(y);
/*     */     }
/*  72 */     else if (tile.isDiggable()) {
/*     */       
/*  74 */       this.entity.dig(x, y);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onNotify(String message) {
/* 102 */     this.messages.add(message);
/*     */   }
/*     */ }


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Entity\PlayerAI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */