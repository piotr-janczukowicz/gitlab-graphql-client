package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDastSiteProfileCreatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R dastSiteProfile(Function<GitLabDastSiteProfileSelector, R> selection);

    List<String> errors();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "14.10")
    @Nullable String id();
}
