package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String title;
    private String sourceBranch;
    private String targetBranch;
    private String description;
    private List<String> labels;
    private Instant mergeAfter;
    private Instant mergeBefore;
    private Boolean removeSourceBranch;

    private GitLabMergeRequestCreateInputBuilder() {}

    public static GitLabMergeRequestCreateInputBuilder builder() {
        return new GitLabMergeRequestCreateInputBuilder();
    }

    public static GitLabMergeRequestCreateInputBuilder builder(final GitLabMergeRequestCreateInput from) {
        return new GitLabMergeRequestCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .title(from.title())
                .sourceBranch(from.sourceBranch())
                .targetBranch(from.targetBranch())
                .description(from.description())
                .labels(from.labels())
                .mergeAfter(from.mergeAfter())
                .mergeBefore(from.mergeBefore())
                .removeSourceBranch(from.removeSourceBranch());
    }

    public GitLabMergeRequestCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder mergeBefore(final Instant mergeBefore) {
        this.mergeBefore = mergeBefore;
        return this;
    }

    public GitLabMergeRequestCreateInputBuilder removeSourceBranch(final Boolean removeSourceBranch) {
        this.removeSourceBranch = removeSourceBranch;
        return this;
    }

    public GitLabMergeRequestCreateInput build() {
        return new GitLabMergeRequestCreateInput(clientMutationId, projectPath, title, sourceBranch, targetBranch, description, labels, mergeAfter, mergeBefore, removeSourceBranch);
    }
}
