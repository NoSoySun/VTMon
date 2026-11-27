{
  inherit: false,
  isNonstandard: null,
  name: "Precise",

  shortDesc: "Multi-hit moves strike the maximum number of times. The final hit is guaranteed to be critical. The user becomes confused if the attack fails to complete.",

  onStart(pokemon) {
    if (this.suppressingAbility(pokemon)) return;
    this.add('-ability', pokemon, 'Precise');
  },

  onModifyMove(move) {
    if (move.category === 'Status' || !move.multihit) return;

    if (Array.isArray(move.multihit)) {
      move.multihit = move.multihit[1];
    }
  },

  onModifyCritRatio(critRatio, source, target, move) {
    if (!move.multihit || move.category === 'Status') return;

    const maxHits = Array.isArray(move.multihit)
      ? move.multihit[1]
      : move.multihit;

    if (move.hit === maxHits) {
      move.willCrit = true;
    }
  },

  onAfterMove(source, target, move) {
    if (!source.hp || !target || !target.hp) return;
    if (!move.multihit || move.category === 'Status') return;

    const maxHits = Array.isArray(move.multihit)
      ? move.multihit[1]
      : move.multihit;

    if (
      source.moveThisTurnResult === false ||
      !move.hit ||
      move.hit < maxHits
    ) {
      source.addVolatile('confusion', source, this.effect);
    }
  },

  flags: {},

  rating: 4,
  num: -1011,
}
