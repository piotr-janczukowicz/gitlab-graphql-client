package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCustomizableDashboardsFilterBuilder {

    private String slug;
    private GitLabCustomizableDashboardCategory category;

    private GitLabProjectCustomizableDashboardsFilterBuilder() {}

    public static GitLabProjectCustomizableDashboardsFilterBuilder builder() {
        return new GitLabProjectCustomizableDashboardsFilterBuilder();
    }

    public static GitLabProjectCustomizableDashboardsFilterBuilder builder(final GitLabProjectCustomizableDashboardsFilter from) {
        return new GitLabProjectCustomizableDashboardsFilterBuilder()
                .slug(from.slug())
                .category(from.category());
    }

    public GitLabProjectCustomizableDashboardsFilterBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabProjectCustomizableDashboardsFilterBuilder category(final GitLabCustomizableDashboardCategory category) {
        this.category = category;
        return this;
    }

    public GitLabProjectCustomizableDashboardsFilter build() {
        return new GitLabProjectCustomizableDashboardsFilter(slug, category);
    }
}
