package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogThirdPartyFlowUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String description,
        @Nullable String name,
        @Deprecated(since = "19.2") @Nullable Boolean isPublic,
        @Experimental @Nullable GitLabAiCatalogItemVisibility visibility,
        @Nullable Boolean release,
        @Nullable String definition,
        @Nullable GitLabAiCatalogVersionBump versionBump) {
    public GitLabAiCatalogThirdPartyFlowUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("description", description)
                .value("name", name)
                .value("public", isPublic)
                .value("visibility", visibility, GitLabAiCatalogItemVisibility::value)
                .value("release", release)
                .value("definition", definition)
                .value("versionBump", versionBump, GitLabAiCatalogVersionBump::value)
                .build();
    }
}
