package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUploadCreateInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Nullable String groupPath,
        Upload file) {
    public GitLabUploadCreateInput {
        requireNonNull(file, "file");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("file", file)
                .build();
    }
}
