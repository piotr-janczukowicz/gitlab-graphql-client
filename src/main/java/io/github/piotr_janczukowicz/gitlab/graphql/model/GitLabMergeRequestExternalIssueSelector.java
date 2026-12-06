package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestExternalIssueSelector {

    String reference();

    @Nullable String title();

    @Nullable String webUrl();
}
