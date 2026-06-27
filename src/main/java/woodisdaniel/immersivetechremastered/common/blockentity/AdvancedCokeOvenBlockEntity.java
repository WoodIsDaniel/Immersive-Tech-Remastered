package woodisdaniel.immersivetechremastered.common.blockentity;

import blusunrize.immersiveengineering.common.register.IEItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import woodisdaniel.immersivetechremastered.common.item.ModItems;
import woodisdaniel.immersivetechremastered.gui.menu.AdvancedCokeOvenMenu;

public class AdvancedCokeOvenBlockEntity extends BlockEntity implements MenuProvider {

    public final ItemStackHandler itemHandler = new ItemStackHandler(2) {

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if(!level.isClientSide()) {
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }
    };

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    //private static final int FLUID_OUTPUT_SLOT = 2;

    protected final ContainerData data;

    private int progress = 0;
    private int maxProgress = 72;

    public AdvancedCokeOvenBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ADVANCED_COKE_OVEN_BE.get(), pos, blockState);

        data = new ContainerData() {

            @Override
            public int get(int i) {

                return switch (i) {
                    case 0 -> AdvancedCokeOvenBlockEntity.this.progress;
                    case 1 -> AdvancedCokeOvenBlockEntity.this.maxProgress;
                    default -> 0;

                };
            }

            @Override
            public void set(int i, int value) {

                switch (i) {
                    case 0: AdvancedCokeOvenBlockEntity.this.progress = value;
                    case 1: AdvancedCokeOvenBlockEntity.this.maxProgress = value;

                }
            }

            @Override
            public int getCount() {
                return 2;

            }
        };
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Advanced Coke Oven");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new AdvancedCokeOvenMenu(i, inventory, this, this.data);

    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());

        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));

        }

        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {

        pTag.put("inventory", itemHandler.serializeNBT(pRegistries));

        pTag.putInt("advanced_coke_over.progress", progress);

        pTag.putInt("advanced_coke_over.max_progress", maxProgress);

        super.saveAdditional(pTag, pRegistries);
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {

        super.loadAdditional(pTag, pRegistries);

        itemHandler.deserializeNBT(pRegistries, pTag.getCompound("inventory"));

        progress = pTag.getInt("advanced_coke_over.progress");

        maxProgress = pTag.getInt("advanced_coke_over.max_progress");
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {

        if(hasRecipe()) {

            increaseCraftingProgress();

            setChanged(level, blockPos, blockState);

            if(hasCraftingFinished()) {

                craftItem();

                resetProgress();
            }
        } else {
            resetProgress();

        }
    }

    private void increaseCraftingProgress() {
        progress++;

    }

    private void resetProgress() {
        progress = 0;
        maxProgress = 72;

    }

    private boolean hasCraftingFinished() {
        return this.progress >= this.maxProgress;

    }

    private void craftItem() {
        // Performs the crafting operation.

        ItemStack output = new ItemStack(IEItems.Ingredients.COAL_COKE, 1);

        itemHandler.extractItem(INPUT_SLOT, 1, false);
        // Consumes one input item.

        itemHandler.setStackInSlot(OUTPUT_SLOT,
                new ItemStack(output.getItem(),
                        itemHandler.getStackInSlot(OUTPUT_SLOT).getCount() + output.getCount()));
        // Adds crafted items to the output slot.
    }

    private boolean hasRecipe() {
        // Determines ddwhether crafting is possible.

        ItemStack output = new ItemStack(IEItems.Ingredients.COAL_COKE, 1);
        // Defines expected output.

        return itemHandler.getStackInSlot(INPUT_SLOT).is(Items.COAL)
                // Input slot must contain raw bismuth.

                && canInsertAmountIntoOutputSlot(output.getCount())
                // Output slot must have enough room.

                && canInsertItemIntoOutputSlot(output);
        // Output slot must contain the same item or be empty.
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        // Checks output item compatibility.

        return itemHandler.getStackInSlot(OUTPUT_SLOT).isEmpty()
                // Output slot is empty.

                || itemHandler.getStackInSlot(OUTPUT_SLOT).getItem() == output.getItem();
        // Or contains the same item.
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        // Checks if the output slot has enough capacity.

        int maxCount =
                itemHandler.getStackInSlot(OUTPUT_SLOT).isEmpty()
                        ? 64
                        : itemHandler.getStackInSlot(OUTPUT_SLOT).getMaxStackSize();
        // Maximum stack size.

        int currentCount = itemHandler.getStackInSlot(OUTPUT_SLOT).getCount();
        // Current number of items.

        return maxCount >= currentCount + count;
        // True if output stack will fit.
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return saveWithoutMetadata(pRegistries);

    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);

    }
}