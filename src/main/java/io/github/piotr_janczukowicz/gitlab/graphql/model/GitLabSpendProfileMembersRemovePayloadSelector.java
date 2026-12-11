package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSpendProfileMembersRemovePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> notMembers(
            Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    <R extends @Nullable Object> List<R> removedMembers(
            Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    <R extends @Nullable Object> @Nullable R spendProfile(
            Function<GitLabSubscriptionSpendProfileSelector, R> selection);
}
