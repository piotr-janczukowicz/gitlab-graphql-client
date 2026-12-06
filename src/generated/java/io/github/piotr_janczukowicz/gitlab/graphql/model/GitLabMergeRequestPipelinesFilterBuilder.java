package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestPipelinesFilterBuilder {

    private GitLabPipelineStatusEnum status;
    private GitLabPipelineScopeEnum scope;
    private String ref;
    private GitLabRefType refType;
    private String sha;
    private String source;
    private List<String> ids;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private String username;

    private GitLabMergeRequestPipelinesFilterBuilder() {}

    public static GitLabMergeRequestPipelinesFilterBuilder builder() {
        return new GitLabMergeRequestPipelinesFilterBuilder();
    }

    public static GitLabMergeRequestPipelinesFilterBuilder builder(final GitLabMergeRequestPipelinesFilter from) {
        return new GitLabMergeRequestPipelinesFilterBuilder()
                .status(from.status())
                .scope(from.scope())
                .ref(from.ref())
                .refType(from.refType())
                .sha(from.sha())
                .source(from.source())
                .ids(from.ids())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .username(from.username());
    }

    public GitLabMergeRequestPipelinesFilterBuilder status(final GitLabPipelineStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder scope(final GitLabPipelineScopeEnum scope) {
        this.scope = scope;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabMergeRequestPipelinesFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestPipelinesFilter build() {
        return new GitLabMergeRequestPipelinesFilter(status, scope, ref, refType, sha, source, ids, updatedAfter, updatedBefore, username);
    }
}
