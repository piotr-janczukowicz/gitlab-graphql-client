package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabJiraProjectSelector {

    String key();

    @Nullable String name();

    int projectId();
}
