package com.santavillage.event;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

public abstract class AbstractEventManager<T, S> {
    protected final Random random;
    protected final Map<T, S> currentStates = new HashMap<>();

    protected AbstractEventManager() {
        this(new Random());
    }

    protected AbstractEventManager(Random random) {
        this.random = Objects.requireNonNull(random, "Random ne peut pas être null");
    }

    public List<String> processRandomEvents(Collection<T> targets, double probability) {
        Objects.requireNonNull(targets, " collection ne peut pas être null");
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("La probabilité doit être entre 0.0 et 1.0");
        }

        List<String> logs = new ArrayList<>();
        for (T target : targets) {
            Objects.requireNonNull(target, "Un élément de la collection est null");
            if (random.nextDouble() < probability) {
                logs.add(applyRandomEffect(target));
            }
        }
        return logs;
    }

    public S getState(T target) {
        return currentStates.getOrDefault(target, getDefaultState());
    }

    protected abstract String applyRandomEffect(T target);

    protected abstract S getDefaultState();
}