package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder {

    private String iid;

    private GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder() {}

    public static GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder builder() {
        return new GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder();
    }

    public static GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder builder(final GitLabMarkdownPathsMarkdownPreviewPathFilter from) {
        return new GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder()
                .iid(from.iid());
    }

    public GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMarkdownPathsMarkdownPreviewPathFilter build() {
        return new GitLabMarkdownPathsMarkdownPreviewPathFilter(iid);
    }
}
