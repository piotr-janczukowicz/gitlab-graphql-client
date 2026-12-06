package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionProjectScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicySchedulePipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionSchedulePolicySelectorImpl implements GitLabPipelineExecutionSchedulePolicySelector {

    private final Cursor cursor;

    GitLabPipelineExecutionSchedulePolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean csp() {
        return cursor.requiredScalar("csp", LeafType.BOOLEAN);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String editPath() {
        return cursor.requiredScalar("editPath", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String policyBlobFilePath() {
        return cursor.requiredScalar("policyBlobFilePath", LeafType.STRING);
    }

    @Override
    public @Nullable String policyConfigurationId() {
        return cursor.scalar("policyConfigurationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyScope(
            final Function<GitLabPolicyScopeSelector, R> selection) {
        return cursor.object("policyScope", child -> selection.apply(new GitLabPolicyScopeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> schedulePipelines(
            final Paging paging, final Function<GitLabPolicySchedulePipelineSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "schedulePipelines",
                child -> selection.apply(new GitLabPolicySchedulePipelineSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer scheduleTimeWindowSeconds() {
        return cursor.scalar("scheduleTimeWindowSeconds", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> upcomingSchedules(
            final Paging paging, final Function<GitLabPipelineExecutionProjectScheduleSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "upcomingSchedules",
                child -> selection.apply(new GitLabPipelineExecutionProjectScheduleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public List<String> warnings() {
        return cursor.requiredScalarList("warnings", LeafType.STRING);
    }

    @Override
    public String yaml() {
        return cursor.requiredScalar("yaml", LeafType.STRING);
    }
}
