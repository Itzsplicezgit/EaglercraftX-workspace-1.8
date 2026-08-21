package net.minecraft.block;

import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockCabbageCrops extends BlockCrops {

    public BlockCabbageCrops() {
        super();
        this.setUnlocalizedName("cabbage_crop");
    }

    @Override
    protected Item getSeed() {
        return Items.cabbage_seeds;
    }

    @Override
    protected Item getCrop() {
        return Items.cabbage;
    }
}