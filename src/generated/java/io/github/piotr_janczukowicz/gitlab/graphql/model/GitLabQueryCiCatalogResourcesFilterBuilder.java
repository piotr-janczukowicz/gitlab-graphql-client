package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryCiCatalogResourcesFilterBuilder {

    private GitLabCiCatalogResourceScope scope;
    private String search;
    private GitLabCiCatalogResourceSort sort;
    private GitLabCiCatalogResourceVerificationLevel verificationLevel;
    private GitLabCiCatalogResourceVerificationLevel excludeVerificationLevel;
    private List<String> topics;
    private GitLabAccessLevelEnum minAccessLevel;
    private List<String> groupIds;

    private GitLabQueryCiCatalogResourcesFilterBuilder() {}

    public static GitLabQueryCiCatalogResourcesFilterBuilder builder() {
        return new GitLabQueryCiCatalogResourcesFilterBuilder();
    }

    public static GitLabQueryCiCatalogResourcesFilterBuilder builder(final GitLabQueryCiCatalogResourcesFilter from) {
        return new GitLabQueryCiCatalogResourcesFilterBuilder()
                .scope(from.scope())
                .search(from.search())
                .sort(from.sort())
                .verificationLevel(from.verificationLevel())
                .excludeVerificationLevel(from.excludeVerificationLevel())
                .topics(from.topics())
                .minAccessLevel(from.minAccessLevel())
                .groupIds(from.groupIds());
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder scope(final GitLabCiCatalogResourceScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder sort(final GitLabCiCatalogResourceSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder verificationLevel(final GitLabCiCatalogResourceVerificationLevel verificationLevel) {
        this.verificationLevel = verificationLevel;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder excludeVerificationLevel(final GitLabCiCatalogResourceVerificationLevel excludeVerificationLevel) {
        this.excludeVerificationLevel = excludeVerificationLevel;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilterBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabQueryCiCatalogResourcesFilter build() {
        return new GitLabQueryCiCatalogResourcesFilter(scope, search, sort, verificationLevel, excludeVerificationLevel, topics, minAccessLevel, groupIds);
    }
}
