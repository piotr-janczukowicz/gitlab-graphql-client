package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCustomizableDashboardVisualizationsFilterBuilder {

    private String slug;

    private GitLabProjectCustomizableDashboardVisualizationsFilterBuilder() {}

    public static GitLabProjectCustomizableDashboardVisualizationsFilterBuilder builder() {
        return new GitLabProjectCustomizableDashboardVisualizationsFilterBuilder();
    }

    public static GitLabProjectCustomizableDashboardVisualizationsFilterBuilder builder(final GitLabProjectCustomizableDashboardVisualizationsFilter from) {
        return new GitLabProjectCustomizableDashboardVisualizationsFilterBuilder()
                .slug(from.slug());
    }

    public GitLabProjectCustomizableDashboardVisualizationsFilterBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabProjectCustomizableDashboardVisualizationsFilter build() {
        return new GitLabProjectCustomizableDashboardVisualizationsFilter(slug);
    }
}
