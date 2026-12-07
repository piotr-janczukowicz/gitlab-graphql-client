package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSpendProfileMembersAddPayloadSelector {

    <R extends @Nullable Object> List<R> addedMembers(
            Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    <R extends @Nullable Object> List<R> alreadyMembers(
            Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> memberErrors(
            Function<GitLabSubscriptionSpendProfileMemberErrorSelector, R> selection);

    <R extends @Nullable Object> List<R> movedMembers(
            Function<GitLabSubscriptionSpendProfileMovedMemberSelector, R> selection);

    <R extends @Nullable Object> @Nullable R spendProfile(
            Function<GitLabSubscriptionSpendProfileSelector, R> selection);
}
