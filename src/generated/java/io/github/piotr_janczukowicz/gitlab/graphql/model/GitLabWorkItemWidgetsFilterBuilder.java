package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetsFilterBuilder {

    private List<GitLabWorkItemWidgetType> exceptTypes;
    private List<GitLabWorkItemWidgetType> onlyTypes;

    private GitLabWorkItemWidgetsFilterBuilder() {}

    public static GitLabWorkItemWidgetsFilterBuilder builder() {
        return new GitLabWorkItemWidgetsFilterBuilder();
    }

    public static GitLabWorkItemWidgetsFilterBuilder builder(final GitLabWorkItemWidgetsFilter from) {
        return new GitLabWorkItemWidgetsFilterBuilder()
                .exceptTypes(from.exceptTypes())
                .onlyTypes(from.onlyTypes());
    }

    public GitLabWorkItemWidgetsFilterBuilder exceptTypes(final List<GitLabWorkItemWidgetType> exceptTypes) {
        this.exceptTypes = exceptTypes;
        return this;
    }

    public GitLabWorkItemWidgetsFilterBuilder onlyTypes(final List<GitLabWorkItemWidgetType> onlyTypes) {
        this.onlyTypes = onlyTypes;
        return this;
    }

    public GitLabWorkItemWidgetsFilter build() {
        return new GitLabWorkItemWidgetsFilter(exceptTypes, onlyTypes);
    }
}
