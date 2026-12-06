package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCustomizableDashboardVisualizationsFilterBuilder {

    private String slug;

    private GitLabGroupCustomizableDashboardVisualizationsFilterBuilder() {}

    public static GitLabGroupCustomizableDashboardVisualizationsFilterBuilder builder() {
        return new GitLabGroupCustomizableDashboardVisualizationsFilterBuilder();
    }

    public static GitLabGroupCustomizableDashboardVisualizationsFilterBuilder builder(final GitLabGroupCustomizableDashboardVisualizationsFilter from) {
        return new GitLabGroupCustomizableDashboardVisualizationsFilterBuilder()
                .slug(from.slug());
    }

    public GitLabGroupCustomizableDashboardVisualizationsFilterBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabGroupCustomizableDashboardVisualizationsFilter build() {
        return new GitLabGroupCustomizableDashboardVisualizationsFilter(slug);
    }
}
