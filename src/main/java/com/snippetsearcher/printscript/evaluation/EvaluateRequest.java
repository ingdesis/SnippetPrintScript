package com.snippetsearcher.printscript.evaluation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

// inputs es opcional: un snippet sin readInput no los necesita.
public record EvaluateRequest(@NotNull String code, @NotBlank String version, List<String> inputs) {

    public List<String> inputsOrEmpty() {
        return inputs == null ? List.of() : inputs;
    }
}
