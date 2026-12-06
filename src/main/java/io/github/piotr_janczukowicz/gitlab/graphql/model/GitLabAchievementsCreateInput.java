package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAchievementsCreateInput(
        @Nullable String clientMutationId,
        String namespaceId,
        String name,
        @Nullable Upload avatar,
        @Nullable String description) {
    public GitLabAchievementsCreateInput {
        requireNonNull(namespaceId, "namespaceId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceId", namespaceId)
                .value("name", name)
                .value("avatar", avatar)
                .value("description", description)
                .build();
    }
}
