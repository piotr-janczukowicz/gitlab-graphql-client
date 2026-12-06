package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Upload avatar,
        String id,
        @Nullable String name,
        @Nullable String path,
        @Nullable GitLabOrganizationVisibility visibility,
        @Experimental @Nullable Boolean policyStoreExperimentEnabled) {
    public GitLabOrganizationUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("avatar", avatar)
                .value("id", id)
                .value("name", name)
                .value("path", path)
                .value("visibility", visibility, GitLabOrganizationVisibility::value)
                .value("policyStoreExperimentEnabled", policyStoreExperimentEnabled)
                .build();
    }
}
