package de.superwelt;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

public class Extras implements ModInitializer {
    @Override
    public void onInitialize() {
        // Schleichen + Rechtsklick: mit Mobs reden
        UseEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (hand != Hand.MAIN_HAND || !player.isSneaking() || !(entity instanceof MobEntity)) return ActionResult.PASS;
            if (!world.isClient()) {
                EntityType<?> t = entity.getType();
                String[] s;
                if (t == EntityType.SHEEP) s = new String[]{"Määäh! Finger weg von meiner Wolle!", "Hast du Gras dabei?", "Mir ist heute richtig flauschig."};
                else if (t == EntityType.PIG) s = new String[]{"Oink! Ich mag Karotten.", "Du denkst doch nicht an Schnitzel, oder?", "Schlamm ist das Beste."};
                else if (t == EntityType.COW) s = new String[]{"Muuuh. Schöner Tag, was?", "Milch gibt es nur mit Eimer."};
                else if (t == EntityType.VILLAGER) s = new String[]{"Hmm! Hast du Smaragde?", "Nachts bleibe ich lieber drinnen."};
                else if (t == EntityType.ZOMBIE) s = new String[]{"Grrr... Gehiiirn... oder Schach?", "Ich bin nur etwas müde."};
                else if (t == EntityType.IRON_GOLEM) s = new String[]{"Ich passe auf dich auf.", "Blumen? Ich liebe Blumen."};
                else s = new String[]{"Hallo, Abenteurer!", "Was für eine verrückte Welt!", "Na, was baust du gerade?"};
                ((ServerPlayerEntity) player).sendMessage(Text.literal("<").append(entity.getName())
                    .append("> " + s[world.getRandom().nextInt(s.length)]), false);
            }
            return ActionResult.SUCCESS;
        });

        // /fliegen: Fliegen im Überlebensmodus an und aus
        CommandRegistrationCallback.EVENT.register((dispatcher, access, env) ->
            dispatcher.register(CommandManager.literal("fliegen").executes(c -> {
                ServerPlayerEntity p = c.getSource().getPlayerOrThrow();
                boolean an = !p.getAbilities().allowFlying;
                p.getAbilities().allowFlying = an;
                if (!an) p.getAbilities().flying = false;
                p.sendAbilitiesUpdate();
                p.sendMessage(Text.literal(an ? "Fliegen AN (2x Leertaste)" : "Fliegen AUS"), true);
                return 1;
            })));
    }
}
