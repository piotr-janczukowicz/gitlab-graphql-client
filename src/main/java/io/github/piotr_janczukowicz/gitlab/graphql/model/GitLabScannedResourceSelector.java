package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabScannedResourceSelector {

    @Nullable String requestMethod();

    @Nullable String url();
}
