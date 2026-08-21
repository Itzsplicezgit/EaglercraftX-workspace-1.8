package net.minecraft.item;

public class ItemAppleCider extends ItemFood {

    public ItemAppleCider(int healAmount, float saturation, boolean isWolfFood) {
        super(healAmount, saturation, isWolfFood);
        this.setUnlocalizedName("apple_cider");
        this.setPotionEffect(22, 1200, 0, 1.0F);
    }
}