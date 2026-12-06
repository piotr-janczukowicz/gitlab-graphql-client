package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryUpstreamRepositoryDissociateInput(
        @Nullable String clientMutationId,
        String name,
        GitLabArtifactRegistryRepositoryFormat format,
        String associationId) {
    public GitLabArtifactRegistryUpstreamRepositoryDissociateInput {
        requireNonNull(name, "name");
        requireNonNull(format, "format");
        requireNonNull(associationId, "associationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("format", format, GitLabArtifactRegistryRepositoryFormat::value)
                .value("associationId", associationId)
                .build();
    }
}
