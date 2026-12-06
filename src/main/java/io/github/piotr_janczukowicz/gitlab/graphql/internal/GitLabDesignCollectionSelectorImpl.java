package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignCollectionSelectorImpl implements GitLabDesignCollectionSelector {

    private static final String TYPE_STRING = "String";
    private static final String TYPE_DESIGN_MANAGEMENT_VERSION_ID = "DesignManagementVersionID";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabDesignCollectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabDesignCollectionCopyState copyState() {
        return cursor.scalar(
                "copyState",
                LeafType.ofEnum(GitLabDesignCollectionCopyState::of, GitLabDesignCollectionCopyState.READY));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R design(
            final GitLabDesignCollectionDesignFilter filter, final Function<GitLabDesignSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "design",
                child -> selection.apply(new GitLabDesignSelectorImpl(child)),
                Argument.of(PARAM_ID, "DesignManagementDesignID", filter.id()),
                Argument.of("filename", TYPE_STRING, filter.filename()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R design(final Function<GitLabDesignSelector, R> selection) {
        return design(GitLabDesignCollectionDesignFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R designAtVersion(
            final String id, final Function<GitLabDesignAtVersionSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "designAtVersion",
                child -> selection.apply(new GitLabDesignAtVersionSelectorImpl(child)),
                Argument.of(PARAM_ID, "DesignManagementDesignAtVersionID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designs(
            final Paging paging,
            final GitLabDesignCollectionDesignsFilter filter,
            final Function<GitLabDesignSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "designs",
                child -> selection.apply(new GitLabDesignSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("atVersion", TYPE_DESIGN_MANAGEMENT_VERSION_ID, filter.atVersion()),
                Argument.of("filenames", "[String!]", filter.filenames()),
                Argument.of("ids", "[DesignManagementDesignID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designs(
            final Paging paging, final Function<GitLabDesignSelector, R> selection) {
        return designs(
                paging, GitLabDesignCollectionDesignsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final GitLabDesignCollectionVersionFilter filter,
            final Function<GitLabDesignVersionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "version",
                child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_DESIGN_MANAGEMENT_VERSION_ID, filter.id()),
                Argument.of("sha", TYPE_STRING, filter.sha()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(final Function<GitLabDesignVersionSelector, R> selection) {
        return version(GitLabDesignCollectionVersionFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabDesignCollectionVersionsFilter filter,
            final Function<GitLabDesignVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "versions",
                child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("earlierOrEqualToSha", TYPE_STRING, filter.earlierOrEqualToSha()),
                Argument.of("earlierOrEqualToId", TYPE_DESIGN_MANAGEMENT_VERSION_ID, filter.earlierOrEqualToId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabDesignVersionSelector, R> selection) {
        return versions(
                paging, GitLabDesignCollectionVersionsFilterBuilder.builder().build(), selection);
    }
}
