package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRequirementSelector {

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.8")
    String iid();

    @Nullable Boolean lastTestReportManuallyCreated();

    @Nullable GitLabTestReportState lastTestReportState();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    GitLabRequirementState state();

    <R extends @Nullable Object> Connection<R> testReports(
            Paging paging, GitLabRequirementTestReportsFilter filter, Function<GitLabTestReportSelector, R> selection);

    <R extends @Nullable Object> Connection<R> testReports(
            Paging paging, Function<GitLabTestReportSelector, R> selection);

    @Nullable String title();

    @Nullable String titleHtml();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabRequirementPermissionsSelector, R> selection);

    String workItemIid();
}
