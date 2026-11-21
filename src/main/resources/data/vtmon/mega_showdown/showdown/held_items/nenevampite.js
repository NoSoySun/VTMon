{
  name: "Nenevampite",
  spritenum: -458,
  megaStone: "Nenevamp-Mega",
  megaEvolves: ["Nenevamp"],
  itemUser: ["Nenevamp"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456287,
  gen: 9,
  isNonstandard: "Future",
}
