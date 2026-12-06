package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabProjectSecurityTrainingSelector {

    @Nullable String description();

    String id();

    boolean isEnabled();

    boolean isPrimary();

    @Nullable String logoUrl();

    String name();

    String url();
}
