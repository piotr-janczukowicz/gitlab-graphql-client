package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabEpicDescendantCountSelector {

    @Nullable Integer closedEpics();

    @Nullable Integer closedIssues();

    @Nullable Integer openedEpics();

    @Nullable Integer openedIssues();
}
