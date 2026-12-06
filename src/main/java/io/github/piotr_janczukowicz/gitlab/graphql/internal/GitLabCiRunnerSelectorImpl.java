package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationMethod;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerSelectorImpl implements GitLabCiRunnerSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabCiRunnerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabCiRunnerAccessLevel accessLevel() {
        return cursor.requiredScalar(
                "accessLevel", LeafType.ofEnum(GitLabCiRunnerAccessLevel::of, GitLabCiRunnerAccessLevel.NOT_PROTECTED));
    }

    @Deprecated(since = "14.8")
    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String adminUrl() {
        return cursor.scalar("adminUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Instant contactedAt() {
        return cursor.scalar("contactedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabCiRunnerCreationMethod creationMethod() {
        return cursor.scalar(
                "creationMethod",
                LeafType.ofEnum(GitLabCiRunnerCreationMethod::of, GitLabCiRunnerCreationMethod.REGISTRATION_TOKEN));
    }

    @Override
    public @Nullable GitLabCiRunnerCreationState creationState() {
        return cursor.scalar(
                "creationState", LeafType.ofEnum(GitLabCiRunnerCreationState::of, GitLabCiRunnerCreationState.STARTED));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String editAdminUrl() {
        return cursor.scalar("editAdminUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String ephemeralAuthenticationToken() {
        return cursor.scalar("ephemeralAuthenticationToken", LeafType.STRING);
    }

    @Override
    public @Nullable String ephemeralRegisterUrl() {
        return cursor.scalar("ephemeralRegisterUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabGroupInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer jobCount(final GitLabCiRunnerJobCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "jobCount",
                LeafType.INT,
                Argument.of("statuses", "[CiJobStatus!]", filter.statuses(), GitLabCiJobStatus::value));
    }

    @Override
    public @Nullable Integer jobCount() {
        return jobCount(GitLabCiRunnerJobCountFilterBuilder.builder().build());
    }

    @Override
    public @Nullable GitLabCiRunnerJobExecutionStatus jobExecutionStatus() {
        return cursor.scalar(
                "jobExecutionStatus",
                LeafType.ofEnum(GitLabCiRunnerJobExecutionStatus::of, GitLabCiRunnerJobExecutionStatus.IDLE));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging,
            final GitLabCiRunnerJobsFilter filter,
            final Function<GitLabCiJobInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "jobs",
                child -> selection.apply(new GitLabCiJobInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("statuses", "[CiJobStatus!]", filter.statuses(), GitLabCiJobStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging, final Function<GitLabCiJobInterfaceSelector, R> selection) {
        return jobs(paging, GitLabCiRunnerJobsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Boolean locked() {
        return cursor.scalar("locked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String maintenanceNote() {
        return cursor.scalar("maintenanceNote", LeafType.STRING);
    }

    @Override
    public @Nullable String maintenanceNoteHtml() {
        return cursor.scalar("maintenanceNoteHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> managers(
            final Paging paging,
            final GitLabCiRunnerManagersFilter filter,
            final Function<GitLabCiRunnerManagerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "managers",
                child -> selection.apply(new GitLabCiRunnerManagerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("systemId", TYPE_STRING, filter.systemId()),
                Argument.of("status", "CiRunnerStatus", filter.status(), GitLabCiRunnerStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> managers(
            final Paging paging, final Function<GitLabCiRunnerManagerSelector, R> selection) {
        return managers(paging, GitLabCiRunnerManagersFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer maximumTimeout() {
        return cursor.scalar("maximumTimeout", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ownerProject(
            final Function<GitLabProjectInterfaceSelector, R> selection) {
        return cursor.object("ownerProject", child -> selection.apply(new GitLabProjectInterfaceSelectorImpl(child)));
    }

    @Override
    public boolean paused() {
        return cursor.requiredScalar("paused", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double privateProjectsMinutesCostFactor() {
        return cursor.scalar("privateProjectsMinutesCostFactor", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer projectCount() {
        return cursor.scalar("projectCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabCiRunnerProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("membership", TYPE_BOOLEAN, filter.membership()),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("searchNamespaces", TYPE_BOOLEAN, filter.searchNamespaces()),
                Argument.of("topics", "[String!]", filter.topics()),
                Argument.of("personal", TYPE_BOOLEAN, filter.personal()),
                Argument.of("sort", TYPE_STRING, filter.sort()),
                Argument.of("namespacePath", "ID", filter.namespacePath()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return projects(paging, GitLabCiRunnerProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Double publicProjectsMinutesCostFactor() {
        return cursor.scalar("publicProjectsMinutesCostFactor", LeafType.FLOAT);
    }

    @Override
    public @Nullable String registerAdminUrl() {
        return cursor.scalar("registerAdminUrl", LeafType.STRING);
    }

    @Override
    public boolean runUntagged() {
        return cursor.requiredScalar("runUntagged", LeafType.BOOLEAN);
    }

    @Override
    public GitLabCiRunnerType runnerType() {
        return cursor.requiredScalar(
                "runnerType", LeafType.ofEnum(GitLabCiRunnerType::of, GitLabCiRunnerType.INSTANCE_TYPE));
    }

    @Override
    public @Nullable String shortSha() {
        return cursor.scalar("shortSha", LeafType.STRING);
    }

    @Override
    public GitLabCiRunnerStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabCiRunnerStatus::of, GitLabCiRunnerStatus.ONLINE));
    }

    @Override
    public List<String> tagList() {
        return cursor.scalarList("tagList", LeafType.STRING);
    }

    @Override
    public @Nullable Instant tokenExpiresAt() {
        return cursor.scalar("tokenExpiresAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant tokenRotationDeadline() {
        return cursor.scalar("tokenRotationDeadline", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabCiRunnerUpgradeStatus upgradeStatus() {
        return cursor.scalar(
                "upgradeStatus", LeafType.ofEnum(GitLabCiRunnerUpgradeStatus::of, GitLabCiRunnerUpgradeStatus.INVALID));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabRunnerPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabRunnerPermissionsSelectorImpl(child)));
    }

    @Override
    public String uuid() {
        return cursor.requiredScalar("uuid", LeafType.STRING);
    }
}
