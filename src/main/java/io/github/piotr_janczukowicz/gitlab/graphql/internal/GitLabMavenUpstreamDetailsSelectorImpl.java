package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsCacheEntriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamRuleSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenUpstreamDetailsSelectorImpl implements GitLabMavenUpstreamDetailsSelector {

    private final Cursor cursor;

    GitLabMavenUpstreamDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> allowRules(
            final Function<GitLabMavenUpstreamRuleSelector, R> selection) {
        return cursor.requiredList(
                "allowRules", child -> selection.apply(new GitLabMavenUpstreamRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cacheEntries(
            final Paging paging,
            final GitLabMavenUpstreamDetailsCacheEntriesFilter filter,
            final Function<GitLabMavenUpstreamCacheEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "cacheEntries",
                child -> selection.apply(new GitLabMavenUpstreamCacheEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("search", "String", filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cacheEntries(
            final Paging paging, final Function<GitLabMavenUpstreamCacheEntrySelector, R> selection) {
        return cacheEntries(
                paging,
                GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public int cacheValidityHours() {
        return cursor.requiredScalar("cacheValidityHours", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> denyRules(
            final Function<GitLabMavenUpstreamRuleSelector, R> selection) {
        return cursor.requiredList(
                "denyRules", child -> selection.apply(new GitLabMavenUpstreamRuleSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int metadataCacheValidityHours() {
        return cursor.requiredScalar("metadataCacheValidityHours", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int registriesCount() {
        return cursor.requiredScalar("registriesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> registryUpstreams(
            final Function<GitLabMavenRegistryUpstreamWithRegistrySelector, R> selection) {
        return cursor.requiredList(
                "registryUpstreams",
                child -> selection.apply(new GitLabMavenRegistryUpstreamWithRegistrySelectorImpl(child)));
    }

    @Override
    public int rulesCount() {
        return cursor.requiredScalar("rulesCount", LeafType.INT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }
}
