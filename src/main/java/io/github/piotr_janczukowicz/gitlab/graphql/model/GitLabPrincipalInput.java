package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabPrincipalInput(Integer id, GitLabPrincipalType type) {
    public GitLabPrincipalInput {
        requireNonNull(id, "id");
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("type", type, GitLabPrincipalType::value)
                .build();
    }
}
