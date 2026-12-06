package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabApiFuzzingScanProfileSelector {

    @Nullable String description();

    @Nullable String name();

    @Nullable String yaml();
}
