package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMembersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMembersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionSpendProfileSelectorImpl implements GitLabSubscriptionSpendProfileSelector {

    private final Cursor cursor;

    GitLabSubscriptionSpendProfileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging,
            final GitLabSubscriptionSpendProfileMembersFilter filter,
            final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "members",
                child -> selection.apply(new GitLabSubscriptionSpendProfileMemberSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("userIds", "[UserID!]", filter.userIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging, final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        return members(
                paging,
                GitLabSubscriptionSpendProfileMembersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Integer membersCount() {
        return cursor.scalar("membersCount", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Double sharedCap() {
        return cursor.scalar("sharedCap", LeafType.FLOAT);
    }

    @Override
    public boolean sharedCapEnabled() {
        return cursor.requiredScalar("sharedCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double sharedCreditsUsed() {
        return cursor.scalar("sharedCreditsUsed", LeafType.FLOAT);
    }
}
