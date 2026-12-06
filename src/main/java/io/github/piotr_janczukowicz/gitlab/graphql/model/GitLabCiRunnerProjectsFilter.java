package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabCiRunnerProjectsFilter(
        @Nullable Boolean membership,
        @Nullable String search,
        @Nullable Boolean searchNamespaces,
        @Nullable List<String> topics,
        @Nullable Boolean personal,
        @Nullable String sort,
        @Nullable String namespacePath) {
    public GitLabCiRunnerProjectsFilter {
        topics = ListUtils.copy(topics);
    }
}
