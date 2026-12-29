package com.example.healing5x;

import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingHealEvent;

@Mod("healing5x")
public class Healing5x {
    public Healing5x() {
        NeoForge.EVENT_BUS.addListener(this::onHeal);
    }

    private void onHeal(LivingHealEvent event) {
        if (event.getEntity() instanceof Player) {
            event.setAmount(event.getAmount() * 5);
        }
    }
}
