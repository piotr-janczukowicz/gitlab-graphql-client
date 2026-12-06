package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdRolloutCreateInput(
        @Nullable String clientMutationId, String organizationId, String versionSetId) {
    public GitLabCdRolloutCreateInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(versionSetId, "versionSetId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("versionSetId", versionSetId)
                .build();
    }
}
