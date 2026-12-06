package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyAggregationDependencyPathsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyAggregationDependencyPathsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyAggregationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageManager;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyAggregationSelectorImpl implements GitLabDependencyAggregationSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabDependencyAggregationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R componentVersion(
            final Function<GitLabComponentVersionSelector, R> selection) {
        return cursor.object(
                "componentVersion", child -> selection.apply(new GitLabComponentVersionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyPaths(
            final GitLabDependencyAggregationDependencyPathsFilter filter,
            final Function<GitLabDependencyPathPageSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "dependencyPaths",
                child -> selection.apply(new GitLabDependencyPathPageSelectorImpl(child)),
                Argument.of("after", TYPE_STRING, filter.after()),
                Argument.of("before", TYPE_STRING, filter.before()),
                Argument.of("limit", "Int", filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyPaths(
            final Function<GitLabDependencyPathPageSelector, R> selection) {
        return dependencyPaths(
                GitLabDependencyAggregationDependencyPathsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> licenses(final Function<GitLabLicenseSelector, R> selection) {
        return cursor.list("licenses", child -> selection.apply(new GitLabLicenseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R location(final Function<GitLabLocationSelector, R> selection) {
        return cursor.object("location", child -> selection.apply(new GitLabLocationSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean malware() {
        return cursor.scalar("malware", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int occurrenceCount() {
        return cursor.requiredScalar("occurrenceCount", LeafType.INT);
    }

    @Override
    public @Nullable GitLabPackageManager packager() {
        return cursor.scalar("packager", LeafType.ofEnum(GitLabPackageManager::of, GitLabPackageManager.BUNDLER));
    }

    @Override
    public @Nullable Integer projectCount() {
        return cursor.scalar("projectCount", LeafType.INT);
    }

    @Override
    public @Nullable GitLabReachabilityType reachability() {
        return cursor.scalar(
                "reachability", LeafType.ofEnum(GitLabReachabilityType::of, GitLabReachabilityType.UNKNOWN));
    }

    @Deprecated(since = "18.1")
    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilities(
            final Paging paging, final Function<GitLabVulnerabilitySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "vulnerabilities",
                child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }

    @Override
    public int vulnerabilityCount() {
        return cursor.requiredScalar("vulnerabilityCount", LeafType.INT);
    }
}
