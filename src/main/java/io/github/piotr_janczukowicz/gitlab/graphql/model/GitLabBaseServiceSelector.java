package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabBaseServiceSelector {

    @Nullable Boolean active();

    @Nullable GitLabServiceType serviceType();

    @Nullable String type();
}
