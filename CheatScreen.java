package de.superwelt;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CheatScreen extends Screen {
    private static final String[][] CHEATS = {
        {"Fliegen an/aus", "fliegen"},
        {"Riesen-Golem", "summon iron_golem ~4 ~ ~4 {attributes:[{id:\"minecraft:scale\",base:3}]}"},
        {"Kreativmodus", "gamemode creative"},
        {"Überleben", "gamemode survival"},
        {"Tag", "time set day"},
        {"Nacht", "time set night"},
        {"Heilen", "effect give @s instant_health 1 10"},
        {"Unverwundbar", "effect give @s resistance 600 4"},
        {"Schnell", "effect give @s speed 600 3"},
        {"Nachtsicht", "effect give @s night_vision 600"},
        {"Monster weg", "kill @e[type=!player,distance=..50]"},
        {"Boss: Feuerkoenig", "summon superwelt:feuerkoenig ~5 ~ ~"},
        {"Boss: Eisfuerst", "summon superwelt:eisfuerst ~5 ~ ~"},
        {"Boss: Schattenlord", "summon superwelt:schattenlord ~5 ~ ~"},
        {"Boss: Titan", "summon superwelt:titan ~5 ~ ~"},
        {"Boss: Chaoskaiser", "summon superwelt:chaoskaiser ~5 ~ ~"},
    };

    public CheatScreen() { super(Text.literal("Cheat-Menü")); }

    @Override
    protected void init() {
        for (int i = 0; i < CHEATS.length; i++) {
            String[] c = CHEATS[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(c[0]),
                    b -> client.player.networkHandler.sendChatCommand(c[1]))
                .dimensions(width / 2 - 155 + (i % 2) * 160, 30 + (i / 2) * 22, 150, 20).build());
        }
    }
}
