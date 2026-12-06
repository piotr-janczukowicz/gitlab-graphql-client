package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectJobsFilterBuilder {

    private List<GitLabCiJobStatus> statuses;
    private Boolean withArtifacts;
    private String name;
    private List<GitLabCiJobSource> sources;
    private GitLabCiJobKind kind;
    private String pipelineIid;

    private GitLabProjectJobsFilterBuilder() {}

    public static GitLabProjectJobsFilterBuilder builder() {
        return new GitLabProjectJobsFilterBuilder();
    }

    public static GitLabProjectJobsFilterBuilder builder(final GitLabProjectJobsFilter from) {
        return new GitLabProjectJobsFilterBuilder()
                .statuses(from.statuses())
                .withArtifacts(from.withArtifacts())
                .name(from.name())
                .sources(from.sources())
                .kind(from.kind())
                .pipelineIid(from.pipelineIid());
    }

    public GitLabProjectJobsFilterBuilder statuses(final List<GitLabCiJobStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabProjectJobsFilterBuilder withArtifacts(final Boolean withArtifacts) {
        this.withArtifacts = withArtifacts;
        return this;
    }

    public GitLabProjectJobsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectJobsFilterBuilder sources(final List<GitLabCiJobSource> sources) {
        this.sources = sources;
        return this;
    }

    public GitLabProjectJobsFilterBuilder kind(final GitLabCiJobKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabProjectJobsFilterBuilder pipelineIid(final String pipelineIid) {
        this.pipelineIid = pipelineIid;
        return this;
    }

    public GitLabProjectJobsFilter build() {
        return new GitLabProjectJobsFilter(statuses, withArtifacts, name, sources, kind, pipelineIid);
    }
}
