{
  name: "kurperorite",
  spritenum: -460,
  megaStone: "Kurperor-Mega",
  megaEvolves: ["Kurperor"],
  itemUser: ["Kurperor"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456289,
  gen: 9,
  isNonstandard: "Future",
}
