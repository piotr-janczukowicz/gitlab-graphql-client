package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineFilterBuilder {

    private String id;
    private String iid;
    private String sha;

    private GitLabProjectPipelineFilterBuilder() {}

    public static GitLabProjectPipelineFilterBuilder builder() {
        return new GitLabProjectPipelineFilterBuilder();
    }

    public static GitLabProjectPipelineFilterBuilder builder(final GitLabProjectPipelineFilter from) {
        return new GitLabProjectPipelineFilterBuilder()
                .id(from.id())
                .iid(from.iid())
                .sha(from.sha());
    }

    public GitLabProjectPipelineFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectPipelineFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectPipelineFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectPipelineFilter build() {
        return new GitLabProjectPipelineFilter(id, iid, sha);
    }
}
