package com.aowen.predcompanion.core.model.data

enum class HeroRole(val roleName: String) {
    Offlane("offlane"),
    Jungle("jungle"),
    Midlane("midlane"),
    Carry("carry"),
    Support("support"),
    Unknown("unknown"),
}

enum class Hero(
    val heroName: String,
    val pathName: String,
    val heroId: Long,
) {
    AKERON(
        "Akeron",
        "DemonKing",
        69
    ),
    ARGUS("Argus", "Emerald", 49),
    AURORA("Aurora", "Aurora", 53),
    BAYLE("Bayle", "Cryptmaker", 70),
    BELICA(
        "Lt. Belica",
        "LtBelica",
        13
    ),
    BORIS("Boris", "Boris", 63),
    COUNTESS(
        "Countess",
        "Countess",
        1
    ),
    CRUNCH("Crunch", "Crunch", 2),
    DEKKER("Dekker", "Dekker", 3),
    DRONGO("Drongo", "Drongo", 4),
    EDEN("Eden", "Mech", 71),
    FENGMAO(
        "Feng Mao",
        "FengMao",
        5
    ),
    FEY("The Fey", "Fey", 6),
    GADGET("Gadget", "Gadget", 7),
    GIDEON("Gideon", "Gideon", 8),
    GREYSTONE(
        "Greystone",
        "Greystone",
        29
    ),
    GRIM("GRIM.exe", "GRIMexe", 52),
    GRUX("Grux", "Grux", 9),
    HOWITZER(
        "Howitzer",
        "Howitzer",
        10
    ),
    IGGYANDSCORCH(
        "Iggy & Scorch",
        "IggyScorch",
        42
    ),
    KALLARI(
        "Kallari",
        "Kallari",
        11
    ),
    KHAIMERA(
        "Khaimera",
        "Khaimera",
        12
    ),
    KIRA("Kira", "Huntress", 24),
    KWANG("Kwang", "Kwang", 44),
    MORIGESH(
        "Morigesh",
        "Morigesh",
        27
    ),
    MOURN("Mourn", "Wood", 60),
    MURDOCK(
        "Murdock",
        "Murdock",
        14
    ),
    MURIEL("Muriel", "Muriel", 15),
    NARBASH(
        "Narbash",
        "Narbash",
        16
    ),
    PHASE("Phase", "Phase", 25),
    RAMPAGE(
        "Rampage",
        "Rampage",
        17
    ),
    RENNA("Renna", "Bright", 67),
    REVENANT(
        "Revenant",
        "Revenant",
        22
    ),
    RIKTOR("Riktor", "Riktor", 18),
    SERATH("Serath", "Serath", 39),
    SEVAROG(
        "Sevarog",
        "Sevarog",
        19
    ),
    SHINBI("Shinbi", "Shinbi", 23),
    SPARROW(
        "Sparrow",
        "Sparrow",
        20
    ),
    STEEL("Steel", "Steel", 21),
    SKYLAR("Skylar", "Boost", 57),
    TWINBLAST(
        "TwinBlast",
        "TwinBlast",
        30
    ),
    TERRA("Terra", "Terra", 54),
    WRAITH("Wraith", "Wraith", 41),
    WUKONG("Wukong", "Wukong", 65),
    YIN("Yin", "Yin", 58),
    ZARUS("Zarus", "Lizard", 31),
    ZINX("Zinx", "Zinx", 55),
    YUREI(
        "Yurei",
        "Tidebinder",
        10000000001
    ),
    UNKNOWN(
        "Unknown",
        "Unknown",
        999
    );
}
