package example.kdupe;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.item.ItemStack;

import static net.minecraft.server.command.CommandManager.literal;

public class KDupeMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("kdupe")
                .requires(source -> source.hasPermissionLevel(2))
                .executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                    ItemStack held = player.getMainHandStack();

                    if (held.isEmpty()) {
                        context.getSource().sendError(
                            net.minecraft.text.Text.literal("Возьми предмет в основную руку.")
                        );
                        return 0;
                    }

                    player.dropItem(held.copy(), false);
                    context.getSource().sendFeedback(
                        () -> net.minecraft.text.Text.literal("Копия предмета выброшена."),
                        false
                    );
                    return Command.SINGLE_SUCCESS;
                })
            )
        );
    }
}
