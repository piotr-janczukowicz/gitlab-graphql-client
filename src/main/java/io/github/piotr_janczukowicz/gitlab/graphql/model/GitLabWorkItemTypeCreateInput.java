package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemTypeCreateInput(
        @Nullable String clientMutationId,
        String name,
        String iconName,
        @Nullable String fullPath,
        @Nullable Boolean enabledByDefaultForNewNamespaces) {
    public GitLabWorkItemTypeCreateInput {
        requireNonNull(name, "name");
        requireNonNull(iconName, "iconName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("iconName", iconName)
                .value("fullPath", fullPath)
                .value("enabledByDefaultForNewNamespaces", enabledByDefaultForNewNamespaces)
                .build();
    }
}
