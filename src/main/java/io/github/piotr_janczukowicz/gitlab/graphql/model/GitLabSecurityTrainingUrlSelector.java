package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSecurityTrainingUrlSelector {

    @Nullable String identifier();

    @Nullable String name();

    @Nullable GitLabTrainingUrlRequestStatus status();

    @Nullable String url();
}
