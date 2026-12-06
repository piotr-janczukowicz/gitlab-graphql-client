package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMlCandidateLinksSelector {

    @Nullable String artifactPath();

    @Nullable String showPath();
}
