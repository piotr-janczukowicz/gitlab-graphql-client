package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUploadDeleteInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Nullable String groupPath,
        String secret,
        String filename) {
    public GitLabUploadDeleteInput {
        requireNonNull(secret, "secret");
        requireNonNull(filename, "filename");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitLabUploadDeleteInput[clientMutationId=" + clientMutationId + ", projectPath=" + projectPath
                + ", groupPath=" + groupPath + ", secret=<redacted>, filename=" + filename + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("secret", secret)
                .value("filename", filename)
                .build();
    }
}
