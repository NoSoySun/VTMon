{
  inherit: false,
  isNonstandard: null,
  name: "Eternal Flame",

  shortDesc: "Turns stat drops affecting it into boosts. Absorbs Fire moves to restore 1/4 max HP and boost Fire attacks by 50%. Fire attacks use Ghost-type effectiveness; Ghost-types boost their STAB.",

  onTryHit(target, source, move) {
    if (target !== source && move.type === 'Fire') {
      move.accuracy = true;

      const activated = !this.effectState.fireBoostActive;
      this.effectState.fireBoostActive = true;
      const healed = this.heal(target.baseMaxhp / 4, target);

      if (!activated && !healed) {
        this.add(
          '-immune', target,
          '[from] ability: Eternal Flame'
        );
      }

      return null;
    }
  },

  onModifySTAB(stab, source, target, move) {
    if (move.category === 'Status') return;
    if (move.type !== 'Fire') return;

    if (source.hasType('Ghost')) {
      return stab * 1.5;
    }
  },

  onSourceEffectiveness(typeMod, target, type, move) {
    if (move.category === 'Status' || move.type !== 'Fire') return;
    return typeMod + this.dex.getEffectiveness('Ghost', type);
  },

  onChangeBoost(boost, target, source, effect) {
    if (effect && effect.id === 'zpower') return;

    for (const stat in boost) {
      if (boost[stat] < 0) {
        boost[stat] *= -1;
      }
    }
  },

  onEnd(pokemon) {
    delete this.effectState.fireBoostActive;
  },

  onModifyAtkPriority: 5,

  onModifyAtk(atk, attacker, defender, move) {
    if (
      move.type === 'Fire' &&
      attacker.hasAbility('eternalflame') &&
      this.effectState.fireBoostActive
    ) {
      this.debug('Eternal Flame: Fire Atk boost');
      return this.chainModify(1.5);
    }
  },

  onModifySpAPriority: 5,

  onModifySpA(spa, attacker, defender, move) {
    if (
      move.type === 'Fire' &&
      attacker.hasAbility('eternalflame') &&
      this.effectState.fireBoostActive
    ) {
      this.debug('Eternal Flame: Fire SpA boost');
      return this.chainModify(1.5);
    }
  },

  flags: {
    breakable: 1,
  },

  rating: 5,
  num: -1013,
}
