package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiBuildNeedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsSpecSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiManualVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobNeedUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobSelectorImpl implements GitLabCiJobSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabCiJobSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public boolean allowFailure() {
        return cursor.requiredScalar("allowFailure", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifacts(
            final Paging paging, final Function<GitLabCiJobArtifactSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "artifacts",
                child -> selection.apply(new GitLabCiJobArtifactSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String browseArtifactsPath() {
        return cursor.scalar("browseArtifactsPath", LeafType.STRING);
    }

    @Override
    public boolean canPlayJob() {
        return cursor.requiredScalar("canPlayJob", LeafType.BOOLEAN);
    }

    @Override
    public boolean cancelable() {
        return cursor.requiredScalar("cancelable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String commitPath() {
        return cursor.scalar("commitPath", LeafType.STRING);
    }

    @Override
    public @Nullable Double coverage() {
        return cursor.scalar("coverage", LeafType.FLOAT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean createdByTag() {
        return cursor.requiredScalar("createdByTag", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R detailedStatus(
            final Function<GitLabDetailedStatusSelector, R> selection) {
        return cursor.object("detailedStatus", child -> selection.apply(new GitLabDetailedStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R downstreamPipeline(
            final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("downstreamPipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public @Nullable Instant erasedAt() {
        return cursor.scalar("erasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer exitCode() {
        return cursor.scalar("exitCode", LeafType.INT);
    }

    @Override
    public @Nullable String expandedEnvironmentName() {
        return cursor.scalar("expandedEnvironmentName", LeafType.STRING);
    }

    @Override
    public @Nullable String failureMessage() {
        return cursor.scalar("failureMessage", LeafType.STRING);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean hasOutdatedDeployment() {
        return cursor.scalar("hasOutdatedDeployment", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> inputs(final Function<GitLabCiInputsFieldSelector, R> selection) {
        return cursor.list("inputs", child -> selection.apply(new GitLabCiInputsFieldSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> inputsSpec(final Function<GitLabCiInputsSpecSelector, R> selection) {
        return cursor.list("inputsSpec", child -> selection.apply(new GitLabCiInputsSpecSelectorImpl(child)));
    }

    @Override
    public @Nullable String jobDescription() {
        return cursor.scalar("jobDescription", LeafType.STRING);
    }

    @Override
    public GitLabCiJobKind kind() {
        return cursor.requiredScalar("kind", LeafType.ofEnum(GitLabCiJobKind::of, GitLabCiJobKind.BUILD));
    }

    @Override
    public @Nullable Boolean manualJob() {
        return cursor.scalar("manualJob", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manualVariables(
            final Paging paging, final Function<GitLabCiManualVariableSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "manualVariables",
                child -> selection.apply(new GitLabCiManualVariableSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> needs(
            final Paging paging, final Function<GitLabCiBuildNeedSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "needs",
                child -> selection.apply(new GitLabCiBuildNeedSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(
            final Function<GitLabPipelineInterfaceSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineInterfaceSelectorImpl(child)));
    }

    @Override
    public @Nullable String playPath() {
        return cursor.scalar("playPath", LeafType.STRING);
    }

    @Override
    public boolean playable() {
        return cursor.requiredScalar("playable", LeafType.BOOLEAN);
    }

    @Deprecated(since = "19.2")
    @Override
    public <R extends @Nullable Object> Connection<R> previousStageJobs(
            final Paging paging, final Function<GitLabCiJobSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "previousStageJobs",
                child -> selection.apply(new GitLabCiJobSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "16.4")
    @Override
    public <R extends @Nullable Object> Connection<R> previousStageJobsOrNeeds(
            final Paging paging, final Function<GitLabJobNeedUnionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "previousStageJobsOrNeeds",
                child -> selection.apply(new GitLabJobNeedUnionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant queuedAt() {
        return cursor.scalar("queuedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Double queuedDuration() {
        return cursor.scalar("queuedDuration", LeafType.FLOAT);
    }

    @Override
    public @Nullable String refName() {
        return cursor.scalar("refName", LeafType.STRING);
    }

    @Override
    public @Nullable String refPath() {
        return cursor.scalar("refPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean retried() {
        return cursor.scalar("retried", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String retryPath() {
        return cursor.scalar("retryPath", LeafType.STRING);
    }

    @Override
    public boolean retryable() {
        return cursor.requiredScalar("retryable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runner(final Function<GitLabCiRunnerSelector, R> selection) {
        return cursor.object("runner", child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runnerManager(
            final Function<GitLabCiRunnerManagerSelector, R> selection) {
        return cursor.object("runnerManager", child -> selection.apply(new GitLabCiRunnerManagerSelectorImpl(child)));
    }

    @Override
    public boolean scheduled() {
        return cursor.requiredScalar("scheduled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant scheduledAt() {
        return cursor.scalar("scheduledAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String schedulingType() {
        return cursor.scalar("schedulingType", LeafType.STRING);
    }

    @Override
    public String shortSha() {
        return cursor.requiredScalar("shortSha", LeafType.STRING);
    }

    @Override
    public @Nullable String source() {
        return cursor.scalar("source", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stage(final Function<GitLabCiStageSelector, R> selection) {
        return cursor.object("stage", child -> selection.apply(new GitLabCiStageSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabCiJobStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabCiJobStatus::of, GitLabCiJobStatus.CREATED));
    }

    @Override
    public boolean stuck() {
        return cursor.requiredScalar("stuck", LeafType.BOOLEAN);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trace(final Function<GitLabCiJobTraceSelector, R> selection) {
        return cursor.object("trace", child -> selection.apply(new GitLabCiJobTraceSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean triggered() {
        return cursor.scalar("triggered", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String userId() {
        return cursor.scalar("userId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabJobPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabJobPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
