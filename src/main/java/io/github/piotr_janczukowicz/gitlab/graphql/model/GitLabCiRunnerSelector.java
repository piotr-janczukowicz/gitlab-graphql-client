package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiRunnerSelector {

    GitLabCiRunnerAccessLevel accessLevel();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "14.8")
    boolean active();

    @Nullable String adminUrl();

    @Nullable Instant contactedAt();

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabCiRunnerCreationMethod creationMethod();

    @Nullable GitLabCiRunnerCreationState creationState();

    @Nullable String description();

    @Nullable String editAdminUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String ephemeralAuthenticationToken();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String ephemeralRegisterUrl();

    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, Function<GitLabGroupInterfaceSelector, R> selection);

    String id();

    @Nullable Integer jobCount(GitLabCiRunnerJobCountFilter filter);

    @Nullable Integer jobCount();

    @Nullable GitLabCiRunnerJobExecutionStatus jobExecutionStatus();

    <R extends @Nullable Object> Connection<R> jobs(
            Paging paging, GitLabCiRunnerJobsFilter filter, Function<GitLabCiJobInterfaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(Paging paging, Function<GitLabCiJobInterfaceSelector, R> selection);

    @Nullable Boolean locked();

    @Nullable String maintenanceNote();

    @Nullable String maintenanceNoteHtml();

    <R extends @Nullable Object> Connection<R> managers(
            Paging paging, GitLabCiRunnerManagersFilter filter, Function<GitLabCiRunnerManagerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> managers(
            Paging paging, Function<GitLabCiRunnerManagerSelector, R> selection);

    @Nullable Integer maximumTimeout();

    <R extends @Nullable Object> @Nullable R ownerProject(Function<GitLabProjectInterfaceSelector, R> selection);

    boolean paused();

    @Nullable Double privateProjectsMinutesCostFactor();

    @Nullable Integer projectCount();

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabCiRunnerProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    @Nullable Double publicProjectsMinutesCostFactor();

    @Nullable String registerAdminUrl();

    boolean runUntagged();

    GitLabCiRunnerType runnerType();

    @Nullable String shortSha();

    GitLabCiRunnerStatus status();

    List<String> tagList();

    @Nullable Instant tokenExpiresAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant tokenRotationDeadline();

    @Nullable GitLabCiRunnerUpgradeStatus upgradeStatus();

    <R extends @Nullable Object> R userPermissions(Function<GitLabRunnerPermissionsSelector, R> selection);

    String uuid();
}
