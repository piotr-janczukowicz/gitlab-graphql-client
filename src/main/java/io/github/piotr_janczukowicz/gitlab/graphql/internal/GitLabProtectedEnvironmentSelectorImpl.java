package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentDeployAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProtectedEnvironmentSelectorImpl implements GitLabProtectedEnvironmentSelector {

    private final Cursor cursor;

    GitLabProtectedEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvalRules(
            final Paging paging, final Function<GitLabProtectedEnvironmentApprovalRuleSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "approvalRules",
                child -> selection.apply(new GitLabProtectedEnvironmentApprovalRuleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployAccessLevels(
            final Paging paging, final Function<GitLabProtectedEnvironmentDeployAccessLevelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "deployAccessLevels",
                child -> selection.apply(new GitLabProtectedEnvironmentDeployAccessLevelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer requiredApprovalCount() {
        return cursor.scalar("requiredApprovalCount", LeafType.INT);
    }
}
