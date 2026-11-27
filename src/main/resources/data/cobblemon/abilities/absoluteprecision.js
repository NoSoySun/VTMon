{
  inherit: false,
  isNonstandard: null,
  name: "Absolute Precision",

  shortDesc: "Multi-hit moves strike the maximum number of times and always critically hit. Eligible single-hit moves strike three times, with the additional hits dealing 20% damage and always critically hitting.",

  onStart(pokemon) {
    if (this.suppressingAbility(pokemon)) return;
    this.add('-ability', pokemon, 'Absolute Precision');
  },

  onModifyMove(move) {
    this.effectState.tripleStrike = false;

    if (move.category === 'Status') return;

    if (move.multihit) {
      if (Array.isArray(move.multihit)) {
        move.multihit = move.multihit[1];
      }

      move.willCrit = true;
    }
  },

  onPrepareHit(source, target, move) {
    if (
      move.category === 'Status' ||
      move.multihit ||
      move.flags['noparentalbond'] ||
      move.flags['charge'] ||
      move.flags['futuremove'] ||
      move.spreadHit ||
      move.isZ ||
      move.isMax ||
      move.ohko ||
      move.damage ||
      move.damageCallback ||
      move.selfdestruct
    ) {
      return;
    }

    move.multihit = 3;
    this.effectState.tripleStrike = true;

    this.debug('Absolute Precision: Triple coordinated attack');
  },

  onModifyCritRatio(critRatio, source, target, move) {
    if (
      this.effectState.tripleStrike &&
      move.hit > 1
    ) {
      move.willCrit = true;
    }
  },

  onModifyDamage(damage, source, target, move) {
    if (
      this.effectState.tripleStrike &&
      move.hit > 1
    ) {
      this.debug('Absolute Precision: Marigueya damage modifier');
      return this.chainModify([819, 4096]);
    }
  },

  onSourceModifySecondaries(secondaries, target, source, move) {
    if (
      this.effectState.tripleStrike &&
      move.id === 'secretpower' &&
      move.hit < 3
    ) {
      return secondaries.filter(
        effect => effect.volatileStatus === 'flinch'
      );
    }
  },

  onAfterMove(source, target, move) {
    this.effectState.tripleStrike = false;
  },

  flags: {},

  rating: 5,
  num: -1012,
}
