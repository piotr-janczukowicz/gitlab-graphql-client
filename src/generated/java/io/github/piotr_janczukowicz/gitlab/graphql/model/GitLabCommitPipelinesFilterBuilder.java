package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCommitPipelinesFilterBuilder {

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

    private GitLabCommitPipelinesFilterBuilder() {}

    public static GitLabCommitPipelinesFilterBuilder builder() {
        return new GitLabCommitPipelinesFilterBuilder();
    }

    public static GitLabCommitPipelinesFilterBuilder builder(final GitLabCommitPipelinesFilter from) {
        return new GitLabCommitPipelinesFilterBuilder()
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

    public GitLabCommitPipelinesFilterBuilder status(final GitLabPipelineStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder scope(final GitLabPipelineScopeEnum scope) {
        this.scope = scope;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabCommitPipelinesFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabCommitPipelinesFilter build() {
        return new GitLabCommitPipelinesFilter(status, scope, ref, refType, sha, source, ids, updatedAfter, updatedBefore, username);
    }
}
