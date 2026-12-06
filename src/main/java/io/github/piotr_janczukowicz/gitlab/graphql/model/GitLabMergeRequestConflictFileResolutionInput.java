package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestConflictFileResolutionInput(
        String ourPath,
        String theirPath,
        @Nullable List<GitLabMergeRequestConflictSectionResolutionInput> sections,
        @Nullable String content) {
    public GitLabMergeRequestConflictFileResolutionInput {
        requireNonNull(ourPath, "ourPath");
        requireNonNull(theirPath, "theirPath");
        sections = ListUtils.copy(sections);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("ourPath", ourPath)
                .value("theirPath", theirPath)
                .values("sections", sections, GitLabMergeRequestConflictSectionResolutionInput::toVariable)
                .value("content", content)
                .build();
    }
}
