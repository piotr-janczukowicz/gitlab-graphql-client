package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectNewMergeRequestPipelinesFilterBuilder {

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
    private String targetBranch;
    private String targetProjectPath;

    private GitLabProjectNewMergeRequestPipelinesFilterBuilder() {}

    public static GitLabProjectNewMergeRequestPipelinesFilterBuilder builder() {
        return new GitLabProjectNewMergeRequestPipelinesFilterBuilder();
    }

    public static GitLabProjectNewMergeRequestPipelinesFilterBuilder builder(final GitLabProjectNewMergeRequestPipelinesFilter from) {
        return new GitLabProjectNewMergeRequestPipelinesFilterBuilder()
                .status(from.status())
                .scope(from.scope())
                .ref(from.ref())
                .refType(from.refType())
                .sha(from.sha())
                .source(from.source())
                .ids(from.ids())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .username(from.username())
                .targetBranch(from.targetBranch())
                .targetProjectPath(from.targetProjectPath());
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder status(final GitLabPipelineStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder scope(final GitLabPipelineScopeEnum scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilterBuilder targetProjectPath(final String targetProjectPath) {
        this.targetProjectPath = targetProjectPath;
        return this;
    }

    public GitLabProjectNewMergeRequestPipelinesFilter build() {
        return new GitLabProjectNewMergeRequestPipelinesFilter(status, scope, ref, refType, sha, source, ids, updatedAfter, updatedBefore, username, targetBranch, targetProjectPath);
    }
}
