package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainEnforcement;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectCiCdSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceGroupsProcessMode;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectCiCdSettingSelectorImpl implements GitLabProjectCiCdSettingSelector {

    private final Cursor cursor;

    GitLabProjectCiCdSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean crossProjectPushForJobTokenAllowed() {
        return cursor.scalar("crossProjectPushForJobTokenAllowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean displayPipelineVariables() {
        return cursor.scalar("displayPipelineVariables", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean groupRunnersEnabled() {
        return cursor.scalar("groupRunnersEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean inboundJobTokenScopeEnabled() {
        return cursor.scalar("inboundJobTokenScopeEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean jobTokenScopeEnabled() {
        return cursor.scalar("jobTokenScopeEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean keepLatestArtifact() {
        return cursor.scalar("keepLatestArtifact", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer maxPipelinesPerMergeTrain() {
        return cursor.scalar("maxPipelinesPerMergeTrain", LeafType.INT);
    }

    @Override
    public @Nullable Boolean mergePipelinesEnabled() {
        return cursor.scalar("mergePipelinesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public GitLabMergeTrainEnforcement mergeTrainEnforcement() {
        return cursor.requiredScalar(
                "mergeTrainEnforcement",
                LeafType.ofEnum(GitLabMergeTrainEnforcement::of, GitLabMergeTrainEnforcement.ALLOW_BYPASS));
    }

    @Override
    public @Nullable Boolean mergeTrainsEnabled() {
        return cursor.scalar("mergeTrainsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean mergeTrainsSkipTrainAllowed() {
        return cursor.requiredScalar("mergeTrainsSkipTrainAllowed", LeafType.BOOLEAN);
    }

    @Override
    public String pipelineVariablesMinimumOverrideRole() {
        return cursor.requiredScalar("pipelineVariablesMinimumOverrideRole", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean pushRepositoryForJobTokenAllowed() {
        return cursor.scalar("pushRepositoryForJobTokenAllowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabResourceGroupsProcessMode resourceGroupDefaultProcessMode() {
        return cursor.scalar(
                "resourceGroupDefaultProcessMode",
                LeafType.ofEnum(GitLabResourceGroupsProcessMode::of, GitLabResourceGroupsProcessMode.UNORDERED));
    }

    @Override
    public @Nullable Boolean skipBranchPipelinesForMrs() {
        return cursor.scalar("skipBranchPipelinesForMrs", LeafType.BOOLEAN);
    }
}
