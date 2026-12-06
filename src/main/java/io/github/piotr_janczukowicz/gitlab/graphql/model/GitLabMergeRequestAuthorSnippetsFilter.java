package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestAuthorSnippetsFilter(
        @Nullable List<String> ids,
        @Nullable GitLabVisibilityScopesEnum visibility,
        @Nullable GitLabTypeEnum type) {
    public GitLabMergeRequestAuthorSnippetsFilter {
        ids = ListUtils.copy(ids);
    }
}
