package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectTextReplaceInput(
        @Nullable String clientMutationId, String projectPath, List<String> replacements) {
    public GitLabProjectTextReplaceInput {
        requireNonNull(projectPath, "projectPath");
        replacements = ListUtils.copyOf(replacements, "replacements");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("replacements", replacements)
                .build();
    }
}
