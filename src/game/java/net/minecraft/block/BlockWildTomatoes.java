package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class BlockWildTomatoes extends BlockBush {

    public BlockWildTomatoes() {
        super(Material.plants);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setUnlocalizedName("wild_tomatoes");
        this.setStepSound(soundTypeGrass);
    }

    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return null;
    }

    public void dropBlockAsItemWithChance(World world, BlockPos blockpos, IBlockState iblockstate, float f, int i) {
        if (!world.isRemote) {
            int count = 1 + world.rand.nextInt(2);
            for (int j = 0; j < count; ++j) {
                spawnAsEntity(world, blockpos, new ItemStack(Items.tomato));
            }
        }
    }
}