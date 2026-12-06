package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabReleaseLinksSelector {

    @Nullable String closedIssuesUrl();

    @Nullable String closedMergeRequestsUrl();

    @Nullable String editUrl();

    @Nullable String mergedMergeRequestsUrl();

    @Nullable String openedIssuesUrl();

    @Nullable String openedMergeRequestsUrl();

    @Nullable String selfUrl();
}
