package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapUserOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsUserOverridesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionBudgetCapsSelectorImpl implements GitLabSubscriptionBudgetCapsSelector {

    private final Cursor cursor;

    GitLabSubscriptionBudgetCapsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double dailyCap() {
        return cursor.scalar("dailyCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean dailyCapEnabled() {
        return cursor.scalar("dailyCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double flatUserCap() {
        return cursor.scalar("flatUserCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean flatUserCapEnabled() {
        return cursor.scalar("flatUserCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R spendProfile(
            final String id, final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        requireNonNull(id, "id");
        return cursor.object(
                "spendProfile",
                child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)),
                Argument.of("id", "String!", id));
    }

    @Override
    public <R extends @Nullable Object> List<R> spendProfiles(
            final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        return cursor.list(
                "spendProfiles", child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)));
    }

    @Override
    public @Nullable Double subscriptionCap() {
        return cursor.scalar("subscriptionCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean subscriptionCapEnabled() {
        return cursor.scalar("subscriptionCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userOverrides(
            final Paging paging,
            final GitLabSubscriptionBudgetCapsUserOverridesFilter filter,
            final Function<GitLabSubscriptionBudgetCapUserOverrideSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "userOverrides",
                child -> selection.apply(new GitLabSubscriptionBudgetCapUserOverrideSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("userIds", "[UserID!]", filter.userIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userOverrides(
            final Paging paging, final Function<GitLabSubscriptionBudgetCapUserOverrideSelector, R> selection) {
        return userOverrides(
                paging,
                GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder.builder().build(),
                selection);
    }
}
