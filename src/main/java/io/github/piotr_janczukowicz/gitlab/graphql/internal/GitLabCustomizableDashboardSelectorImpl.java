package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardGridHeight;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableDashboardSelectorImpl implements GitLabCustomizableDashboardSelector {

    private final Cursor cursor;

    GitLabCustomizableDashboardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabCustomizableDashboardCategory category() {
        return cursor.requiredScalar(
                "category",
                LeafType.ofEnum(
                        GitLabCustomizableDashboardCategory::of, GitLabCustomizableDashboardCategory.ANALYTICS));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configurationProject(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("configurationProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson filters() {
        return cursor.scalar("filters", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable GitLabCustomizableDashboardGridHeight gridHeight() {
        return cursor.scalar(
                "gridHeight",
                LeafType.ofEnum(
                        GitLabCustomizableDashboardGridHeight::of, GitLabCustomizableDashboardGridHeight.DEFAULT));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> panels(
            final Paging paging, final Function<GitLabCustomizableDashboardPanelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "panels",
                child -> selection.apply(new GitLabCustomizableDashboardPanelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public boolean userDefined() {
        return cursor.requiredScalar("userDefined", LeafType.BOOLEAN);
    }
}
