package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabTopicSelector {

    @Nullable String avatarUrl();

    @Nullable String description();

    @Nullable String descriptionHtml();

    String id();

    String name();

    String title();
}
