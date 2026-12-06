package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineShaFilterBuilder {

    private GitLabShaFormat format;

    private GitLabPipelineShaFilterBuilder() {}

    public static GitLabPipelineShaFilterBuilder builder() {
        return new GitLabPipelineShaFilterBuilder();
    }

    public static GitLabPipelineShaFilterBuilder builder(final GitLabPipelineShaFilter from) {
        return new GitLabPipelineShaFilterBuilder()
                .format(from.format());
    }

    public GitLabPipelineShaFilterBuilder format(final GitLabShaFormat format) {
        this.format = format;
        return this;
    }

    public GitLabPipelineShaFilter build() {
        return new GitLabPipelineShaFilter(format);
    }
}
