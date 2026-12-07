package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Integer lockVersion;
    private String title;
    private String targetBranch;
    private String description;
    private GitLabMergeRequestNewState state;
    private OptionalNull<String> timeEstimate;
    private OptionalNull<Instant> mergeAfter;
    private OptionalNull<Instant> mergeBefore;
    private Boolean removeSourceBranch;
    private Boolean overrideRequestedChanges;

    private GitLabMergeRequestUpdateInputBuilder() {}

    public static GitLabMergeRequestUpdateInputBuilder builder() {
        return new GitLabMergeRequestUpdateInputBuilder();
    }

    public static GitLabMergeRequestUpdateInputBuilder builder(final GitLabMergeRequestUpdateInput from) {
        return new GitLabMergeRequestUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .lockVersion(from.lockVersion())
                .title(from.title())
                .targetBranch(from.targetBranch())
                .description(from.description())
                .state(from.state())
                .timeEstimate(from.timeEstimate())
                .mergeAfter(from.mergeAfter())
                .mergeBefore(from.mergeBefore())
                .removeSourceBranch(from.removeSourceBranch())
                .overrideRequestedChanges(from.overrideRequestedChanges());
    }

    public GitLabMergeRequestUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder state(final GitLabMergeRequestNewState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder timeEstimate(final OptionalNull<String> timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder mergeAfter(final OptionalNull<Instant> mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder mergeBefore(final OptionalNull<Instant> mergeBefore) {
        this.mergeBefore = mergeBefore;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder removeSourceBranch(final Boolean removeSourceBranch) {
        this.removeSourceBranch = removeSourceBranch;
        return this;
    }

    public GitLabMergeRequestUpdateInputBuilder overrideRequestedChanges(final Boolean overrideRequestedChanges) {
        this.overrideRequestedChanges = overrideRequestedChanges;
        return this;
    }

    public GitLabMergeRequestUpdateInput build() {
        return new GitLabMergeRequestUpdateInput(clientMutationId, projectPath, iid, lockVersion, title, targetBranch, description, state, timeEstimate, mergeAfter, mergeBefore, removeSourceBranch, overrideRequestedChanges);
    }
}
