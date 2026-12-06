package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCustomizableDashboardsFilterBuilder {

    private String slug;
    private GitLabCustomizableDashboardCategory category;

    private GitLabGroupCustomizableDashboardsFilterBuilder() {}

    public static GitLabGroupCustomizableDashboardsFilterBuilder builder() {
        return new GitLabGroupCustomizableDashboardsFilterBuilder();
    }

    public static GitLabGroupCustomizableDashboardsFilterBuilder builder(final GitLabGroupCustomizableDashboardsFilter from) {
        return new GitLabGroupCustomizableDashboardsFilterBuilder()
                .slug(from.slug())
                .category(from.category());
    }

    public GitLabGroupCustomizableDashboardsFilterBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabGroupCustomizableDashboardsFilterBuilder category(final GitLabCustomizableDashboardCategory category) {
        this.category = category;
        return this;
    }

    public GitLabGroupCustomizableDashboardsFilter build() {
        return new GitLabGroupCustomizableDashboardsFilter(slug, category);
    }
}
