package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDeploymentsOrderByInput(
        @Nullable GitLabSortDirectionEnum createdAt,
        @Nullable GitLabSortDirectionEnum finishedAt) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("createdAt", createdAt, GitLabSortDirectionEnum::value)
                .value("finishedAt", finishedAt, GitLabSortDirectionEnum::value)
                .build();
    }
}
