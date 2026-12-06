package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineJobFilterBuilder {

    private String id;
    private String name;

    private GitLabPipelineJobFilterBuilder() {}

    public static GitLabPipelineJobFilterBuilder builder() {
        return new GitLabPipelineJobFilterBuilder();
    }

    public static GitLabPipelineJobFilterBuilder builder(final GitLabPipelineJobFilter from) {
        return new GitLabPipelineJobFilterBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitLabPipelineJobFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineJobFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPipelineJobFilter build() {
        return new GitLabPipelineJobFilter(id, name);
    }
}
