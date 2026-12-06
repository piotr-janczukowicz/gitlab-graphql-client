package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAdminSetDuoAvailabilityInput(
        @Nullable String clientMutationId,
        String groupId,
        GitLabDuoAvailability availability,
        @Nullable Boolean clearDescendants) {
    public GitLabAdminSetDuoAvailabilityInput {
        requireNonNull(groupId, "groupId");
        requireNonNull(availability, "availability");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupId", groupId)
                .value("availability", availability, GitLabDuoAvailability::value)
                .value("clearDescendants", clearDescendants)
                .build();
    }
}
