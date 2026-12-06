package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiModelSelectionNamespaceUpdateInput(
        @Nullable String clientMutationId,
        String groupId,
        List<GitLabAiModelSelectionFeatures> features,
        String offeredModelRef) {
    public GitLabAiModelSelectionNamespaceUpdateInput {
        requireNonNull(groupId, "groupId");
        features = ListUtils.copyOf(features, "features");
        requireNonNull(offeredModelRef, "offeredModelRef");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupId", groupId)
                .values("features", features, GitLabAiModelSelectionFeatures::value)
                .value("offeredModelRef", offeredModelRef)
                .build();
    }
}
