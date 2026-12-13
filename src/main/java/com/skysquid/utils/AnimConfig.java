package com.skysquid.utils;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

/** config/skysquidutils.toml. Forge lo crea solo y relee los cambios al guardar. */
public final class AnimConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue SECONDS, HIT_DELAY, FREED_TICKS, FINISH_TICKS,
            WINDOW, PUSH_ROUNDS, PUSH_COOLDOWN, PUSH_TICKS, PUSH_DELAY;
    public static final ForgeConfigSpec.DoubleValue PUSH_RANGE, PUSH_BLOCKS, PUSH_DAMAGE;
    public static final ForgeConfigSpec.BooleanValue PUSH_ENABLED;
    public static final ForgeConfigSpec.ConfigValue<String> PUSH_FILE, PUSH_STRUGGLE, PUSH_WIN, PUSH_LOSE;
    public static final ForgeConfigSpec.BooleanValue SPECIAL_POSE, SHOW_TIME;
    public static final ForgeConfigSpec.ConfigValue<String> ON_TIMEOUT, FILE, RESTORE_FILE, EMOTE_COMMAND,
            DOWNED, DUEL_TOP, DUEL_BOTTOM, FREED_WINNER, FREED_LOSER, FINISH_ATTACKER, FINISH_VICTIM;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();

        b.push("tumbado");
        SECONDS = b.comment("Cuantos segundos dura alguien tumbado. 0 = sin limite. Se pausa durante el duelo.")
                .defineInRange("segundos", 60, 0, 3600);
        ON_TIMEOUT = b.comment("Que pasa al acabarse el tiempo: \"eliminar\" o \"revivir\"")
                .defineInList("al_terminar", "revivir", List.of("eliminar", "revivir"));
        SHOW_TIME = b.comment("Mostrarle al tumbado los segundos que le quedan")
                .define("mostrar_tiempo", true);
        HIT_DELAY = b.comment("Ticks tras caer en los que un golpe todavia no inicia el duelo (20 = 1 segundo)")
                .defineInRange("espera_golpe_ticks", 20, 0, 200);
        SPECIAL_POSE = b.comment("Ejecutar tambien /morpher <jugador> specialpose true")
                .define("specialpose", true);
        b.pop();

        b.comment("Nombres de las animaciones. Dejar \"\" para no reproducir ninguna.").push("animaciones");
        FILE = b.comment("Archivo en morpher/animations (sin .animation.json)").define("archivo", "downed");
        RESTORE_FILE = b.comment("Archivo al que vuelve el jugador al levantarse. \"empty\" = por defecto")
                .define("archivo_al_levantarse", "empty");
        DOWNED = b.comment("Emote en bucle mientras esta tumbado").define("tumbado", "downed");
        DUEL_TOP = b.comment("Duelo: el de arriba (bucle)").define("duelo_arriba", "duel_top");
        DUEL_BOTTOM = b.comment("Duelo: el de abajo (bucle)").define("duelo_abajo", "duel_bottom");
        FREED_WINNER = b.comment("Se libera: el que estaba abajo").define("liberado", "freed_winner");
        FREED_LOSER = b.comment("Se libera: el que estaba arriba").define("empujado", "freed_loser");
        FINISH_ATTACKER = b.comment("Remate: el atacante").define("remate_atacante", "finish_attacker");
        FINISH_VICTIM = b.comment("Remate: la victima").define("remate_victima", "finish_victim");
        EMOTE_COMMAND = b.comment("Comando para reproducir un emote. {player} y {anim} se reemplazan")
                .define("comando_emote", "morpher {player} play {anim} true forced");
        FREED_TICKS = b.comment("Duracion de la escena de liberacion, en ticks")
                .defineInRange("duracion_liberacion", 32, 1, 600);
        FINISH_TICKS = b.comment("Duracion de la escena de remate, en ticks")
                .defineInRange("duracion_remate", 40, 1, 600);
        b.pop();

        b.push("duelo");
        WINDOW = b.comment("Margen para acertar, en milisegundos. Menos = mas dificil")
                .defineInRange("ventana_ms", 180, 60, 600);
        b.pop();

        b.comment("Empuje (tecla F). Si cambias la distancia usa /skysquidutils reload").push("empuje");
        PUSH_ENABLED = b.define("activado", true);
        PUSH_RANGE = b.comment("Que tan cerca hay que estar, en bloques").defineInRange("distancia", 0.5, 0.5, 4.0);
        PUSH_BLOCKS = b.comment("Bloques que sale empujado el perdedor").defineInRange("bloques", 4.0, 0.0, 8.0);
        PUSH_DAMAGE = b.comment("Vida que pierde (2 = 1 corazon)").defineInRange("dano", 4.0, 0.0, 20.0);
        PUSH_ROUNDS = b.defineInRange("rondas", 5, 1, 20);
        PUSH_COOLDOWN = b.comment("Segundos antes de poder empujar otra vez").defineInRange("espera_segundos", 10, 0, 600);
        PUSH_TICKS = b.comment("Duracion de los emotes finales, en ticks").defineInRange("duracion_final", 40, 1, 600);
        PUSH_DELAY = b.comment("Ticks desde que empieza el emote final hasta el empujon").defineInRange("retraso_empujon", 8, 0, 600);
        PUSH_FILE = b.comment("Archivo de animaciones donde estan estos emotes. \"\" = no cambiar el del jugador")
                .define("archivo", "");
        PUSH_STRUGGLE = b.define("emote_forcejeo", "emote.zumo_priori");
        PUSH_WIN = b.define("emote_ganador", "emote.zumo_final_win");
        PUSH_LOSE = b.define("emote_perdedor", "emote.zumo_final_lose");
        b.pop();

        SPEC = b.build();
    }

    private AnimConfig() {}
}
