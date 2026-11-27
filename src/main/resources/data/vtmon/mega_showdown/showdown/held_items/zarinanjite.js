{
  name: "zarinanjite",
  spritenum: -460,
  megaStone: "Zarinanjo-Mega",
  megaEvolves: ["Zarinanjo"],
  itemUser: ["Zarinanjo"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456289,
  gen: 9,
  isNonstandard: "Future",
}
