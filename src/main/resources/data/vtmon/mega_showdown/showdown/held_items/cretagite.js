{
  name: "Cretagite",
  spritenum: -461,
  megaStone: "Cretage-Mega",
  megaEvolves: ["Cretage"],
  itemUser: ["Cretage"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456290,
  gen: 9,
  isNonstandard: "Future",
}
