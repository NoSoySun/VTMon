{
    onStart(pokemon) {
        let activated = false;

        for (const target of pokemon.adjacentFoes()) {
            if (!activated) {
                this.add(
                    '-ability', pokemon,
                    'Imperial Presence', 'boost'
                );
                activated = true;
            }

            if (target.volatiles['substitute']) {
                this.add('-immune', target);
            } else {
                this.boost(
                    {atk: -1, spa: -1},
                    target, pokemon, null, true
                );
            }
        }

        this.field.setWeather('primordialsea');
    },

    onFoeTryMove(target, source, move) {
        const targetAllExceptions = [
            'perishsong',
            'flowershield',
            'rototiller'
        ];

        if (
            move.target === 'foeSide' ||
            (
                move.target === 'all' &&
                !targetAllExceptions.includes(move.id)
            )
        ) {
            return;
        }

        const holder = this.effectState.target;

        if (
            (source.isAlly(holder) ||
                move.target === 'all') &&
            move.priority > 0.1
        ) {
            this.attrLastMove('[still]');
            this.add(
                'cant', holder,
                'ability: Imperial Presence',
                move, '[of] ' + target
            );

            return false;
        }
    },

    onAnySetWeather(target, source, weather) {
        const strongWeathers = [
            'desolateland',
            'primordialsea',
            'deltastream'
        ];

        if (
            this.field.getWeather().id === 'primordialsea' &&
            !strongWeathers.includes(weather.id)
        ) {
            return false;
        }
    },

    onEnd(pokemon) {
        if (this.field.weatherState.source !== pokemon) {
            return;
        }

        for (const target of this.getAllActive()) {
            if (target === pokemon) continue;

            if (
                target.hasAbility('primordialsea') ||
                target.hasAbility('imperialpresence')
            ) {
                this.field.weatherState.source = target;
                return;
            }
        }

        this.field.clearWeather();
    },

    flags: {
        breakable: 1,
    },

    name: "Imperial Presence",
    rating: 5,
    num: -426991,
}