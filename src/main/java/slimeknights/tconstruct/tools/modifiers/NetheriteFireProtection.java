package slimeknights.tconstruct.tools.modifiers;

import java.util.Map;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.ArmorHurtEvent;
import slimeknights.tconstruct.library.tools.helper.ModifierUtil;
import slimeknights.tconstruct.tools.data.ModifierIds;

/**
 * Vanilla netherite armor is fire resistant ({@code canBeHurtBy} checks the item's fire resistant component).
 * Tinkers' Construct armor with the Netherite modifier is not marked fire resistant, so fire damage still
 * hurts its durability. NeoForge fires {@link ArmorHurtEvent} with the damage source and lets us zero the
 * durability damage per slot, reproducing vanilla netherite behavior.
 */
public final class NetheriteFireProtection {
  private NetheriteFireProtection() {}

  public static void onArmorHurt(ArmorHurtEvent event) {
    if (!event.getDamageSource().is(DamageTypeTags.IS_FIRE)) {
      return;
    }

    for (Map.Entry<EquipmentSlot, ArmorHurtEvent.ArmorEntry> entry : event.getArmorMap().entrySet()) {
      ItemStack stack = entry.getValue().armorItemStack;
      if (!stack.isEmpty() && ModifierUtil.getModifierLevel(stack, ModifierIds.netherite) > 0) {
        event.setNewDamage(entry.getKey(), 0.0F);
      }
    }
  }
}
