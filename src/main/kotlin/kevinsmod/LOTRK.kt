package kevinsmod

import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

/**
 * LOTRK — Lord of the Rings: Kotlin Edition
 *
 * A Minecraft Fabric mod bringing the magic of Middle-earth into the game,
 * powered by SpellEngine (https://github.com/ZsoltMolnarrr/SpellEngine).
 *
 * Magic schools:
 *  - Elven   → spells of healing and light (spell_power:healing / spell_power:arcane)
 *  - Istari  → spells of the Wizards, raw elemental force (spell_power:lightning)
 *  - Shadow  → dark spells of the Nazgûl and Sauron (spell_power:soul)
 *
 * Spells are fully data-driven via JSON files in:
 *   data/lotrk/spell/<spell_id>.json
 * SpellEngine picks these up automatically — no Java/Kotlin registration needed.
 *
 * Custom magic schools (lotrk:elven, lotrk:istari, lotrk:shadow) will be
 * registered here in a future update via SpellSchools.register(...) once
 * the SpellPower attribute pipeline is confirmed compatible.
 */
object LOTRK : ModInitializer {

    const val MOD_ID = "lotrk"

    val logger = LoggerFactory.getLogger(MOD_ID)!!

    override fun onInitialize() {
        logger.info("Initialising LOTRK — the magic of Middle-earth awakens.")

        // Spells are loaded automatically by SpellEngine from:
        //   data/lotrk/spell/*.json
        //
        // Spell books and scrolls are generated automatically by SpellEngine
        // from the tags in:
        //   data/lotrk/tags/spell_book/*.json
        //   data/lotrk/tags/spell_scroll/*.json
        //
        // Future: register custom items (staffs, wands) and custom spell schools here.

        logger.info("LOTRK initialised — Speak, friend, and cast.")
    }
}
