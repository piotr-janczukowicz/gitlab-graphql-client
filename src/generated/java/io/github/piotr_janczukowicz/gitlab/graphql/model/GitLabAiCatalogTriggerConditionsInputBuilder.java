package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogTriggerConditionsInputBuilder {

    private GitLabAiCatalogTriggerConditionsGroupInput mention;
    private GitLabAiCatalogTriggerConditionsGroupInput assign;
    private GitLabAiCatalogTriggerConditionsGroupInput assignReviewer;
    private GitLabAiCatalogTriggerConditionsGroupInput pipelineHooks;
    private GitLabAiCatalogTriggerConditionsGroupInput mergeRequestReady;
    private GitLabAiCatalogTriggerConditionsGroupInput mergeRequestCodeConflict;
    private GitLabAiCatalogTriggerConditionsGroupInput mergeRequest;
    private GitLabAiCatalogTriggerConditionsGroupInput workItem;
    private GitLabAiCatalogTriggerConditionsGroupInput commitToDefaultBranch;
    private GitLabAiCatalogTriggerConditionsGroupInput scheduled;

    private GitLabAiCatalogTriggerConditionsInputBuilder() {}

    public static GitLabAiCatalogTriggerConditionsInputBuilder builder() {
        return new GitLabAiCatalogTriggerConditionsInputBuilder();
    }

    public static GitLabAiCatalogTriggerConditionsInputBuilder builder(final GitLabAiCatalogTriggerConditionsInput from) {
        return new GitLabAiCatalogTriggerConditionsInputBuilder()
                .mention(from.mention())
                .assign(from.assign())
                .assignReviewer(from.assignReviewer())
                .pipelineHooks(from.pipelineHooks())
                .mergeRequestReady(from.mergeRequestReady())
                .mergeRequestCodeConflict(from.mergeRequestCodeConflict())
                .mergeRequest(from.mergeRequest())
                .workItem(from.workItem())
                .commitToDefaultBranch(from.commitToDefaultBranch())
                .scheduled(from.scheduled());
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder mention(final GitLabAiCatalogTriggerConditionsGroupInput mention) {
        this.mention = mention;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder assign(final GitLabAiCatalogTriggerConditionsGroupInput assign) {
        this.assign = assign;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder assignReviewer(final GitLabAiCatalogTriggerConditionsGroupInput assignReviewer) {
        this.assignReviewer = assignReviewer;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder pipelineHooks(final GitLabAiCatalogTriggerConditionsGroupInput pipelineHooks) {
        this.pipelineHooks = pipelineHooks;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder mergeRequestReady(final GitLabAiCatalogTriggerConditionsGroupInput mergeRequestReady) {
        this.mergeRequestReady = mergeRequestReady;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder mergeRequestCodeConflict(final GitLabAiCatalogTriggerConditionsGroupInput mergeRequestCodeConflict) {
        this.mergeRequestCodeConflict = mergeRequestCodeConflict;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder mergeRequest(final GitLabAiCatalogTriggerConditionsGroupInput mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder workItem(final GitLabAiCatalogTriggerConditionsGroupInput workItem) {
        this.workItem = workItem;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder commitToDefaultBranch(final GitLabAiCatalogTriggerConditionsGroupInput commitToDefaultBranch) {
        this.commitToDefaultBranch = commitToDefaultBranch;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInputBuilder scheduled(final GitLabAiCatalogTriggerConditionsGroupInput scheduled) {
        this.scheduled = scheduled;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsInput build() {
        return new GitLabAiCatalogTriggerConditionsInput(mention, assign, assignReviewer, pipelineHooks, mergeRequestReady, mergeRequestCodeConflict, mergeRequest, workItem, commitToDefaultBranch, scheduled);
    }
}
