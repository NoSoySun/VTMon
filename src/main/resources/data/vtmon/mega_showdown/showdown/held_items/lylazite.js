{
  name: "lylazite",
  spritenum: -460,
  megaStone: "Lylaze-Mega",
  megaEvolves: ["Lylaze"],
  itemUser: ["Lylaze"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456289,
  gen: 9,
  isNonstandard: "Future",
}
