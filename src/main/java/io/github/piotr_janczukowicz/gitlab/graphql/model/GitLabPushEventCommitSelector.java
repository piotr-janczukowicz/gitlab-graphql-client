package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPushEventCommitSelector {

    int count();

    @Nullable String from();

    @Nullable String title();

    @Nullable String to();
}
