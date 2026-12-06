package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryUpstreamTestConnectionInput(
        @Nullable String clientMutationId,
        GitLabArtifactRegistryRepositoryFormat format,
        String url,
        @Nullable GitLabArtifactRegistryRemoteCredentialsInput credentials) {
    public GitLabArtifactRegistryUpstreamTestConnectionInput {
        requireNonNull(format, "format");
        requireNonNull(url, "url");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("format", format, GitLabArtifactRegistryRepositoryFormat::value)
                .value("url", url)
                .value("credentials", credentials, GitLabArtifactRegistryRemoteCredentialsInput::toVariable)
                .build();
    }
}
