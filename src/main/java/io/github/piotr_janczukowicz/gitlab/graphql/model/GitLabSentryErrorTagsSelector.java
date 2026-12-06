package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSentryErrorTagsSelector {

    @Nullable String level();

    @Nullable String logger();
}
