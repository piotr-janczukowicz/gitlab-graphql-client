package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabIssueStatusCountsTypeSelector {

    @Nullable Integer all();

    @Nullable Integer closed();

    @Nullable Integer opened();
}
