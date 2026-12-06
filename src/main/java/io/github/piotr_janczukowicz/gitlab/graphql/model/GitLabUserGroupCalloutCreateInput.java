package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserGroupCalloutCreateInput(@Nullable String clientMutationId, String featureName, String groupId) {
    public GitLabUserGroupCalloutCreateInput {
        requireNonNull(featureName, "featureName");
        requireNonNull(groupId, "groupId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("featureName", featureName)
                .value("groupId", groupId)
                .build();
    }
}
