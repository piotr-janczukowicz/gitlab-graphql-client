package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectComponentUsagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectUsageSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceSelectorImpl implements GitLabCiCatalogResourceSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabCiCatalogResourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean archived() {
        return cursor.scalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String fullPath() {
        return cursor.scalar("fullPath", LeafType.STRING);
    }

    @Override
    public @Nullable String icon() {
        return cursor.scalar("icon", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int last30DayUsageCount() {
        return cursor.requiredScalar("last30DayUsageCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant latestReleasedAt() {
        return cursor.scalar("latestReleasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectComponentUsages(
            final Paging paging,
            final GitLabCiCatalogResourceProjectComponentUsagesFilter filter,
            final Function<GitLabCiCatalogResourceProjectUsageSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "projectComponentUsages",
                child -> selection.apply(new GitLabCiCatalogResourceProjectUsageSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("versionId", "CiCatalogResourcesVersionID", filter.versionId()),
                Argument.of("versionIds", "[CiCatalogResourcesVersionID!]", filter.versionIds()),
                Argument.of("componentName", TYPE_STRING, filter.componentName()),
                Argument.of(
                        "sort",
                        "CiCatalogResourceProjectUsageSort",
                        filter.sort(),
                        GitLabCiCatalogResourceProjectUsageSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectComponentUsages(
            final Paging paging, final Function<GitLabCiCatalogResourceProjectUsageSelector, R> selection) {
        return projectComponentUsages(
                paging,
                GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public int starCount() {
        return cursor.requiredScalar("starCount", LeafType.INT);
    }

    @Override
    public @Nullable String starrersPath() {
        return cursor.scalar("starrersPath", LeafType.STRING);
    }

    @Override
    public List<String> topics() {
        return cursor.scalarList("topics", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiCatalogResourceVerificationLevel verificationLevel() {
        return cursor.scalar(
                "verificationLevel",
                LeafType.ofEnum(
                        GitLabCiCatalogResourceVerificationLevel::of,
                        GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabCiCatalogResourceVersionsFilter filter,
            final Function<GitLabCiCatalogResourceVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabCiCatalogResourceVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("name", TYPE_STRING, filter.name()),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabCiCatalogResourceVersionSelector, R> selection) {
        return versions(
                paging, GitLabCiCatalogResourceVersionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable GitLabVisibilityLevelsEnum visibilityLevel() {
        return cursor.scalar(
                "visibilityLevel", LeafType.ofEnum(GitLabVisibilityLevelsEnum::of, GitLabVisibilityLevelsEnum.PRIVATE));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
