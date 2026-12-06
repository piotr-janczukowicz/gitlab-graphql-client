package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSastCiConfigurationAnalyzersEntityInput(
        String name, Boolean enabled, @Nullable List<GitLabSastCiConfigurationEntityInput> variables) {
    public GitLabSastCiConfigurationAnalyzersEntityInput {
        requireNonNull(name, "name");
        requireNonNull(enabled, "enabled");
        variables = ListUtils.copy(variables);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("enabled", enabled)
                .values("variables", variables, GitLabSastCiConfigurationEntityInput::toVariable)
                .build();
    }
}
