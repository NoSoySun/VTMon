{
  name: "Nenebrisite",
  spritenum: -459,
  megaStone: "Nenebris-Mega",
  megaEvolves: ["Nenebris"],
  itemUser: ["Nenebris"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456288,
  gen: 9,
  isNonstandard: "Future",
}
