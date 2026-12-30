package com.estrativarus.amasmas.entity;

import com.estrativarus.amasmas.Amasmas;
import com.estrativarus.amasmas.day.SistemaDiasSavedData;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

@EventBusSubscriber(modid = Amasmas.MOD_ID)
public final class GiantSpawnEvents {

    private static final int DIA_INICIO =
            21;

    /*
     * Solo bloquea antes del día de inicio. A partir de ahí no toca
     * el resultado, y deciden las reglas de IntelligentGiant.
     */
    @SubscribeEvent
    public static void onGiantSpawnPlacement(
            MobSpawnEvent.SpawnPlacementCheck event
    ) {

        if (event.getEntityType()
                != ModEntities.GIGANTE.get()) {

            return;
        }

        ServerLevel level =
                event.getLevel().getLevel();

        int diaActual =
                SistemaDiasSavedData
                        .get(level.getServer())
                        .getDiaActual();

        if (diaActual < DIA_INICIO) {

            event.setResult(
                    MobSpawnEvent
                            .SpawnPlacementCheck
                            .Result
                            .FAIL
            );
        }
    }

    private GiantSpawnEvents() {
    }
}
