package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestConflictSectionResolutionInput(
        String sectionId, GitLabMergeRequestConflictSide resolution) {
    public GitLabMergeRequestConflictSectionResolutionInput {
        requireNonNull(sectionId, "sectionId");
        requireNonNull(resolution, "resolution");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("sectionId", sectionId)
                .value("resolution", resolution, GitLabMergeRequestConflictSide::value)
                .build();
    }
}
