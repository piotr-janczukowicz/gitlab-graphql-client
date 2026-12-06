package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParams;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitMemberGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitMemberGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitQueryTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSelectorImpl implements GitLabOrbitSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabOrbitSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R access(final Function<GitLabOrbitAccessSelector, R> selection) {
        return cursor.object("access", child -> selection.apply(new GitLabOrbitAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> excludedGroups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "excludedGroups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging,
            final GitLabOrbitGroupsFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ids", "[ID!]", filter.ids()),
                Argument.of(
                        "not",
                        "BaseGroupsResolverNegatedParams",
                        filter.not(),
                        GitLabBaseGroupsResolverNegatedParams::toVariable),
                Argument.of("topLevelOnly", TYPE_BOOLEAN, filter.topLevelOnly()),
                Argument.of("ownedOnly", TYPE_BOOLEAN, filter.ownedOnly()),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("sort", TYPE_STRING, filter.sort()),
                Argument.of("parentPath", "ID", filter.parentPath()),
                Argument.of("includeSubgroups", TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of(
                        "visibilityLevel",
                        "VisibilityLevelsEnum",
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("allAvailable", TYPE_BOOLEAN, filter.allAvailable()),
                Argument.of("markedForDeletionOn", "Date", filter.markedForDeletionOn()),
                Argument.of("active", TYPE_BOOLEAN, filter.active()),
                Argument.of("aimedForDeletion", TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("enabled", TYPE_BOOLEAN, filter.enabled()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        return groups(paging, GitLabOrbitGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberGroups(
            final Paging paging,
            final GitLabOrbitMemberGroupsFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "memberGroups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("enabled", TYPE_BOOLEAN, filter.enabled()),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberGroups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        return memberGroups(
                paging, GitLabOrbitMemberGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> queryTemplates(
            final Function<GitLabOrbitQueryTemplateSelector, R> selection) {
        return cursor.list("queryTemplates", child -> selection.apply(new GitLabOrbitQueryTemplateSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R schema(final Function<GitLabOrbitSchemaSelector, R> selection) {
        return cursor.object("schema", child -> selection.apply(new GitLabOrbitSchemaSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R serviceStatus(
            final Function<GitLabOrbitServiceStatusSelector, R> selection) {
        return cursor.object(
                "serviceStatus", child -> selection.apply(new GitLabOrbitServiceStatusSelectorImpl(child)));
    }
}
