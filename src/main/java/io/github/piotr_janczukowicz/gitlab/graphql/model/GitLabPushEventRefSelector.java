package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPushEventRefSelector {

    @Nullable Integer count();

    @Nullable String name();

    String type();
}
