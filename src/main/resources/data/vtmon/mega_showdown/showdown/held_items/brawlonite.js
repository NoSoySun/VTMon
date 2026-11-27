{
  name: "Brawlonite",
  spritenum: -460,
  megaStone: "Brawlony-Mega",
  megaEvolves: ["Brawlony"],
  itemUser: ["Brawlony"],
  onTakeItem(item, source) {
    if (item.megaEvolves.includes(source.baseSpecies.baseSpecies)) return false;
    return true;
  },
  num: -456289,
  gen: 9,
  isNonstandard: "Future",
}
