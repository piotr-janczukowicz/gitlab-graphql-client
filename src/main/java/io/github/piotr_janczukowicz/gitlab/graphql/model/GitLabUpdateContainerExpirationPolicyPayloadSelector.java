package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUpdateContainerExpirationPolicyPayloadSelector {

    @Nullable String clientMutationId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R containerExpirationPolicy(
            Function<GitLabContainerExpirationPolicySelector, R> selection);

    <R extends @Nullable Object> @Nullable R containerTagsExpirationPolicy(
            Function<GitLabContainerTagsExpirationPolicySelector, R> selection);

    List<String> errors();
}
