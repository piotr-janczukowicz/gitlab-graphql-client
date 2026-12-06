package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionsOrderBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelSelectorImpl implements GitLabMlModelSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabMlModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R links(final Function<GitLabMlModelLinksSelector, R> selection) {
        return cursor.requiredObject("_links", child -> selection.apply(new GitLabMlModelLinksSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer candidateCount() {
        return cursor.scalar("candidateCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> candidates(
            final Paging paging, final Function<GitLabMlCandidateSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "candidates",
                child -> selection.apply(new GitLabMlCandidateSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String defaultExperimentPath() {
        return cursor.scalar("defaultExperimentPath", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestVersion(
            final Function<GitLabMlModelVersionSelector, R> selection) {
        return cursor.object("latestVersion", child -> selection.apply(new GitLabMlModelVersionSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final GitLabMlModelVersionFilter filter, final Function<GitLabMlModelVersionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "version",
                child -> selection.apply(new GitLabMlModelVersionSelectorImpl(child)),
                Argument.of("modelVersionId", "MlModelVersionID", filter.modelVersionId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(final Function<GitLabMlModelVersionSelector, R> selection) {
        return version(GitLabMlModelVersionFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer versionCount() {
        return cursor.scalar("versionCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabMlModelVersionsFilter filter,
            final Function<GitLabMlModelVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabMlModelVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("version", TYPE_STRING, filter.version()),
                Argument.of("orderBy", "MlModelVersionsOrderBy", filter.orderBy(), GitLabMlModelVersionsOrderBy::value),
                Argument.of("sort", "SortDirectionEnum", filter.sort(), GitLabSortDirectionEnum::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabMlModelVersionSelector, R> selection) {
        return versions(paging, GitLabMlModelVersionsFilterBuilder.builder().build(), selection);
    }
}
