package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiModelBoundaryFilterBuilder {

    private String fullPath;
    private Boolean instance;

    private GitLabQueryAiModelBoundaryFilterBuilder() {}

    public static GitLabQueryAiModelBoundaryFilterBuilder builder() {
        return new GitLabQueryAiModelBoundaryFilterBuilder();
    }

    public static GitLabQueryAiModelBoundaryFilterBuilder builder(final GitLabQueryAiModelBoundaryFilter from) {
        return new GitLabQueryAiModelBoundaryFilterBuilder()
                .fullPath(from.fullPath())
                .instance(from.instance());
    }

    public GitLabQueryAiModelBoundaryFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabQueryAiModelBoundaryFilterBuilder instance(final Boolean instance) {
        this.instance = instance;
        return this;
    }

    public GitLabQueryAiModelBoundaryFilter build() {
        return new GitLabQueryAiModelBoundaryFilter(fullPath, instance);
    }
}
