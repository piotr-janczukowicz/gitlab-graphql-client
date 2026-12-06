package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkPolicySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceFrameworkSelectorImpl implements GitLabComplianceFrameworkSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabComplianceFrameworkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvalPolicies(
            final Paging paging, final Function<GitLabScanResultPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "approvalPolicies",
                child -> selection.apply(new GitLabScanResultPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String color() {
        return cursor.requiredScalar("color", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> complianceRequirements(
            final Paging paging, final Function<GitLabComplianceRequirementSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "complianceRequirements",
                child -> selection.apply(new GitLabComplianceRequirementSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean isDefault() {
        return cursor.scalar("default", LeafType.BOOLEAN);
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public String namespaceId() {
        return cursor.requiredScalar("namespaceId", LeafType.STRING);
    }

    @Deprecated(since = "17.4")
    @Override
    public @Nullable String pipelineConfigurationFullPath() {
        return cursor.scalar("pipelineConfigurationFullPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            final Paging paging, final Function<GitLabPipelineExecutionPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pipelineExecutionPolicies",
                child -> selection.apply(new GitLabPipelineExecutionPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            final Paging paging, final Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pipelineExecutionSchedulePolicies",
                child -> selection.apply(new GitLabPipelineExecutionSchedulePolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            final Paging paging, final Function<GitLabScanExecutionPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "scanExecutionPolicies",
                child -> selection.apply(new GitLabScanExecutionPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "19.0")
    @Override
    public <R extends @Nullable Object> Connection<R> scanResultPolicies(
            final Paging paging, final Function<GitLabScanResultPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "scanResultPolicies",
                child -> selection.apply(new GitLabScanResultPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityPolicies(
            final Paging paging, final Function<GitLabComplianceFrameworkPolicySummarySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "securityPolicies",
                child -> selection.apply(new GitLabComplianceFrameworkPolicySummarySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            final Paging paging, final Function<GitLabVulnerabilityManagementPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "vulnerabilityManagementPolicies",
                child -> selection.apply(new GitLabVulnerabilityManagementPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
