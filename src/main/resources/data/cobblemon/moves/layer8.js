{
    num: -1010,
    accuracy: true,
    basePower: 0,
    category: "Special",
    name: "Layer 8",
    pp: 10,
    priority: 0,
    flags: { protect: 1 },
    target: "allAdjacentFoes",
    type: "Steel",
    onModifyType(move, source) {
        move.type = source.species.id === "binughtcorrupted"
            ? "Bug"
            : "Steel";
    },
    damageCallback(pokemon, target) {
        return Math.floor(target.maxhp / 8);
    },
    onAfterMoveSecondarySelf(source, target) {
        if (source.baseSpecies.baseSpecies === "Binught" && !source.transformed) {
            const newForme = source.species.id === "binughtcorrupted"
                ? "Binught"
                : "Binught-Corrupted";
            source.formeChange(newForme, this.effect, true, "[msg]");
        }
    },
    secondary: null,
    contestType: "Clever",
}
