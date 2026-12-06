package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceFrameworkSelector {

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging, Function<GitLabScanResultPolicySelector, R> selection);

    String color();

    <R extends @Nullable Object> Connection<R> complianceRequirements(
            Paging paging, Function<GitLabComplianceRequirementSelector, R> selection);

    @Nullable Boolean isDefault();

    String description();

    String editPath();

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    String namespaceId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    @Nullable String pipelineConfigurationFullPath();

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging, Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging, Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging, Function<GitLabScanExecutionPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.0")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging, Function<GitLabScanResultPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging, Function<GitLabComplianceFrameworkPolicySummarySelector, R> selection);

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging, Function<GitLabVulnerabilityManagementPolicySelector, R> selection);
}
