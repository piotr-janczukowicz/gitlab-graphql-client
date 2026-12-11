package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionSpendProfileSelector {

    String id();

    boolean isDefault();

    <R extends @Nullable Object> Connection<R> members(
            Paging paging,
            GitLabSubscriptionSpendProfileMembersFilter filter,
            Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> members(
            Paging paging, Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection);

    @Nullable Integer membersCount();

    String name();

    @Nullable Double sharedCap();

    boolean sharedCapEnabled();

    @Nullable Double sharedCreditsUsed();
}
