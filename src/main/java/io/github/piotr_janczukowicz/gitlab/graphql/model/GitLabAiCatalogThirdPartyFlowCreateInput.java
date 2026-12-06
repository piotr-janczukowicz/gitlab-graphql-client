package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogThirdPartyFlowCreateInput(
        @Nullable String clientMutationId,
        String description,
        String name,
        String projectId,
        @Deprecated(since = "19.2") @Nullable Boolean isPublic,
        @Experimental @Nullable GitLabAiCatalogItemVisibility visibility,
        @Nullable Boolean release,
        String definition) {
    public GitLabAiCatalogThirdPartyFlowCreateInput {
        requireNonNull(description, "description");
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
        requireNonNull(definition, "definition");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("name", name)
                .value("projectId", projectId)
                .value("public", isPublic)
                .value("visibility", visibility, GitLabAiCatalogItemVisibility::value)
                .value("release", release)
                .value("definition", definition)
                .build();
    }
}
