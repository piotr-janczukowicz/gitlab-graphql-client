package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryManifestDeleteInput(
        @Nullable String clientMutationId, String name, String imageId, String digest) {
    public GitLabArtifactRegistryManifestDeleteInput {
        requireNonNull(name, "name");
        requireNonNull(imageId, "imageId");
        requireNonNull(digest, "digest");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("imageId", imageId)
                .value("digest", digest)
                .build();
    }
}
