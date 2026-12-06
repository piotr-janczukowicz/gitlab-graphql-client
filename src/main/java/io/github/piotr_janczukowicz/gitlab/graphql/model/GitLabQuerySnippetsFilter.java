package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabQuerySnippetsFilter(
        @Nullable List<String> ids,
        @Nullable GitLabVisibilityScopesEnum visibility,
        @Nullable String authorId,
        @Nullable String projectId,
        @Nullable GitLabTypeEnum type,
        @Nullable Boolean explore) {
    public GitLabQuerySnippetsFilter {
        ids = ListUtils.copy(ids);
    }
}
