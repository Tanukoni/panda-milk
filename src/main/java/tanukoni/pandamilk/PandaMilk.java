package tanukoni.pandamilk;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;

/**
 * Panda Milk: clic derecho con un cubo vacío sobre un panda adulto = cubo de leche.
 * Funciona igual que ordeñar una vaca (sin cooldown, las crías no dan leche).
 */
public class PandaMilk implements ModInitializer {
	public static final String MOD_ID = "pandamilk";

	@Override
	public void onInitialize() {
		UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
			// Se compara por el id del registro ("minecraft:panda") para no depender
			// de dónde esté declarada la constante del panda en 26.3.
			if (player.isSpectator()
					|| !"minecraft:panda".equals(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString())) {
				return InteractionResult.PASS;
			}

			ItemStack held = player.getItemInHand(hand);
			if (!held.is(Items.BUCKET)) {
				return InteractionResult.PASS;
			}

			// Los pandas bebé no se pueden ordeñar (igual que las vacas).
			if (entity instanceof LivingEntity living && living.isBaby()) {
				return InteractionResult.PASS;
			}

			// En el cliente solo confirmamos (anima el brazo y envía el paquete);
			// el servidor es quien entrega la leche.
			if (level.isClientSide()) {
				return InteractionResult.SUCCESS;
			}

			player.playSound(SoundEvents.COW_MILK, 1.0F, 1.0F);
			// Igual que la vaca: gasta 1 cubo (no en creativo) y da el cubo de leche.
			ItemStack result = ItemUtils.createFilledResult(held, player, Items.MILK_BUCKET.getDefaultInstance());
			player.setItemInHand(hand, result);
			return InteractionResult.SUCCESS;
		});
	}
}
