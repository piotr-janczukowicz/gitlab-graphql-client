package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraServiceProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraServiceProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabJiraServiceSelectorImpl implements GitLabJiraServiceSelector {

    private final Cursor cursor;

    GitLabJiraServiceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabJiraServiceProjectsFilter filter,
            final Function<GitLabJiraProjectSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "projects",
                child -> selection.apply(new GitLabJiraProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("name", "String", filter.name()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabJiraProjectSelector, R> selection) {
        return projects(paging, GitLabJiraServiceProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable GitLabServiceType serviceType() {
        return cursor.scalar(
                "serviceType", LeafType.ofEnum(GitLabServiceType::of, GitLabServiceType.APPLE_APP_STORE_SERVICE));
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }
}
