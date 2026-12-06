package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput(
        @Nullable String clientMutationId,
        String groupId,
        GitLabAiFeatures feature,
        Boolean allowlistEnabled,
        List<String> allowlistModelRefs) {
    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput {
        requireNonNull(groupId, "groupId");
        requireNonNull(feature, "feature");
        requireNonNull(allowlistEnabled, "allowlistEnabled");
        allowlistModelRefs = ListUtils.copyOf(allowlistModelRefs, "allowlistModelRefs");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupId", groupId)
                .value("feature", feature, GitLabAiFeatures::value)
                .value("allowlistEnabled", allowlistEnabled)
                .value("allowlistModelRefs", allowlistModelRefs)
                .build();
    }
}
