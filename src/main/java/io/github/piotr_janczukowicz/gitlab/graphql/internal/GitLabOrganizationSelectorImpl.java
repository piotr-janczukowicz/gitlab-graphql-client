package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParams;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactCentralRepositoriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactCentralRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactRegistryRepositoriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdApplicationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdApplicationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdEnvironmentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationClusterAgentFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationOrganizationUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationOrganizationUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSecurityMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSecurityMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationWorkItemTypesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationWorkItemTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectArchived;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedContextQuotaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrganizationSelectorImpl implements GitLabOrganizationSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String SORT = "sort";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_ID = "id";
    private static final String SEARCH = "search";

    private final Cursor cursor;

    GitLabOrganizationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R analytics(final Function<GitLabAnalyticsSelector, R> selection) {
        return cursor.object("analytics", child -> selection.apply(new GitLabAnalyticsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactCentral(
            final Function<GitLabArtifactCentralSelector, R> selection) {
        return cursor.object("artifactCentral", child -> selection.apply(new GitLabArtifactCentralSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactCentralRepositories(
            final Paging paging,
            final GitLabOrganizationArtifactCentralRepositoriesFilter filter,
            final Function<GitLabArtifactCentralRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "artifactCentralRepositories",
                child -> selection.apply(new GitLabArtifactCentralRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "format",
                        "ArtifactCentralRepositoryFormat",
                        filter.format(),
                        GitLabArtifactCentralRepositoryFormat::value),
                Argument.of(
                        "formats",
                        "[ArtifactCentralRepositoryFormat!]",
                        filter.formats(),
                        GitLabArtifactCentralRepositoryFormat::value),
                Argument.of(
                        "kind",
                        "ArtifactCentralRepositoryKind",
                        filter.kind(),
                        GitLabArtifactCentralRepositoryKind::value),
                Argument.of(
                        "kinds",
                        "[ArtifactCentralRepositoryKind!]",
                        filter.kinds(),
                        GitLabArtifactCentralRepositoryKind::value),
                Argument.of(
                        SORT,
                        "ArtifactCentralRepositorySort",
                        filter.sort(),
                        GitLabArtifactCentralRepositorySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactCentralRepositories(
            final Paging paging, final Function<GitLabArtifactCentralRepositorySelector, R> selection) {
        return artifactCentralRepositories(
                paging,
                GitLabOrganizationArtifactCentralRepositoriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactCentralRepository(
            final String name, final Function<GitLabArtifactCentralRepositoryDetailsSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "artifactCentralRepository",
                child -> selection.apply(new GitLabArtifactCentralRepositoryDetailsSelectorImpl(child)),
                Argument.of(PARAM_NAME, "String!", name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactCentralTrial(
            final Function<GitLabArtifactCentralTrialSelector, R> selection) {
        return cursor.object(
                "artifactCentralTrial", child -> selection.apply(new GitLabArtifactCentralTrialSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactRegistry(
            final Function<GitLabArtifactCentralSelector, R> selection) {
        return cursor.object(
                "artifactRegistry", child -> selection.apply(new GitLabArtifactCentralSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactRegistryRepositories(
            final Paging paging,
            final GitLabOrganizationArtifactRegistryRepositoriesFilter filter,
            final Function<GitLabArtifactCentralRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "artifactRegistryRepositories",
                child -> selection.apply(new GitLabArtifactCentralRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "format",
                        "ArtifactCentralRepositoryFormat",
                        filter.format(),
                        GitLabArtifactCentralRepositoryFormat::value),
                Argument.of(
                        "formats",
                        "[ArtifactCentralRepositoryFormat!]",
                        filter.formats(),
                        GitLabArtifactCentralRepositoryFormat::value),
                Argument.of(
                        "kind",
                        "ArtifactCentralRepositoryKind",
                        filter.kind(),
                        GitLabArtifactCentralRepositoryKind::value),
                Argument.of(
                        "kinds",
                        "[ArtifactCentralRepositoryKind!]",
                        filter.kinds(),
                        GitLabArtifactCentralRepositoryKind::value),
                Argument.of(
                        SORT,
                        "ArtifactCentralRepositorySort",
                        filter.sort(),
                        GitLabArtifactCentralRepositorySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactRegistryRepositories(
            final Paging paging, final Function<GitLabArtifactCentralRepositorySelector, R> selection) {
        return artifactRegistryRepositories(
                paging,
                GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactRegistryRepository(
            final String name, final Function<GitLabArtifactCentralRepositoryDetailsSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "artifactRegistryRepository",
                child -> selection.apply(new GitLabArtifactCentralRepositoryDetailsSelectorImpl(child)),
                Argument.of(PARAM_NAME, "String!", name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactRegistryTrial(
            final Function<GitLabArtifactCentralTrialSelector, R> selection) {
        return cursor.object(
                "artifactRegistryTrial", child -> selection.apply(new GitLabArtifactCentralTrialSelectorImpl(child)));
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cdApplication(
            final String id, final Function<GitLabCdApplicationSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "cdApplication",
                child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)),
                Argument.of(PARAM_ID, "CdApplicationID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cdApplications(
            final Paging paging,
            final GitLabOrganizationCdApplicationsFilter filter,
            final Function<GitLabCdApplicationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "cdApplications",
                child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("status", "CdApplicationStatus", filter.status(), GitLabCdApplicationStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cdApplications(
            final Paging paging, final Function<GitLabCdApplicationSelector, R> selection) {
        return cdApplications(
                paging, GitLabOrganizationCdApplicationsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cdAvailableAgents(
            final Paging paging, final Function<GitLabClusterAgentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "cdAvailableAgents",
                child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public List<String> cdAvailableDeployDrivers() {
        return cursor.scalarList("cdAvailableDeployDrivers", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cdEnvironment(
            final String id, final Function<GitLabCdEnvironmentSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "cdEnvironment",
                child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)),
                Argument.of(PARAM_ID, "CdEnvironmentID!", id));
    }

    @Override
    public List<GitLabCdEnvironmentTier> cdEnvironmentTiers() {
        return cursor.scalarList(
                "cdEnvironmentTiers",
                LeafType.ofEnum(GitLabCdEnvironmentTier::of, GitLabCdEnvironmentTier.DEVELOPMENT));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cdEnvironments(
            final Paging paging,
            final GitLabOrganizationCdEnvironmentsFilter filter,
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "cdEnvironments",
                child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("tier", "CdEnvironmentTier", filter.tier(), GitLabCdEnvironmentTier::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("applicationId", "CdApplicationID", filter.applicationId()),
                Argument.of("status", "CdEnvironmentStatus", filter.status(), GitLabCdEnvironmentStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cdEnvironments(
            final Paging paging, final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cdEnvironments(
                paging, GitLabOrganizationCdEnvironmentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cdRollout(
            final String id, final Function<GitLabCdRolloutSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "cdRollout",
                child -> selection.apply(new GitLabCdRolloutSelectorImpl(child)),
                Argument.of(PARAM_ID, "CdRolloutID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cdService(
            final String id, final Function<GitLabCdServiceSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "cdService",
                child -> selection.apply(new GitLabCdServiceSelectorImpl(child)),
                Argument.of(PARAM_ID, "CdServiceID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cdVersionSet(
            final String id, final Function<GitLabCdVersionSetSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "cdVersionSet",
                child -> selection.apply(new GitLabCdVersionSetSelectorImpl(child)),
                Argument.of(PARAM_ID, "CdVersionSetID!", id));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging,
            final GitLabOrganizationGroupsFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "groups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ids", TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(
                        "not",
                        "BaseGroupsResolverNegatedParams",
                        filter.not(),
                        GitLabBaseGroupsResolverNegatedParams::toVariable),
                Argument.of("topLevelOnly", TYPE_BOOLEAN, filter.topLevelOnly()),
                Argument.of("ownedOnly", TYPE_BOOLEAN, filter.ownedOnly()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of("parentPath", "ID", filter.parentPath()),
                Argument.of("includeSubgroups", TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of(
                        "visibilityLevel",
                        "VisibilityLevelsEnum",
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("allAvailable", TYPE_BOOLEAN, filter.allAvailable()),
                Argument.of("markedForDeletionOn", "Date", filter.markedForDeletionOn()),
                Argument.of("active", TYPE_BOOLEAN, filter.active()),
                Argument.of("aimedForDeletion", TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("withKnowledgeGraphEnabled", TYPE_BOOLEAN, filter.withKnowledgeGraphEnabled()),
                Argument.of("withDuoAgentPlatformEnabled", TYPE_BOOLEAN, filter.withDuoAgentPlatformEnabled()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        return groups(paging, GitLabOrganizationGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizationUsers(
            final Paging paging,
            final GitLabOrganizationOrganizationUsersFilter filter,
            final Function<GitLabOrganizationUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "organizationUsers",
                child -> selection.apply(new GitLabOrganizationUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizationUsers(
            final Paging paging, final Function<GitLabOrganizationUserSelector, R> selection) {
        return organizationUsers(
                paging,
                GitLabOrganizationOrganizationUsersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyStore(
            final Function<GitLabPolicyStoreSelector, R> selection) {
        return cursor.object("policyStore", child -> selection.apply(new GitLabPolicyStoreSelectorImpl(child)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabOrganizationProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("membership", TYPE_BOOLEAN, filter.membership()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("searchNamespaces", TYPE_BOOLEAN, filter.searchNamespaces()),
                Argument.of("topics", "[String!]", filter.topics()),
                Argument.of("personal", TYPE_BOOLEAN, filter.personal()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of("namespacePath", "ID", filter.namespacePath()),
                Argument.of("ids", TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("fullPaths", "[String!]", filter.fullPaths()),
                Argument.of("withIssuesEnabled", TYPE_BOOLEAN, filter.withIssuesEnabled()),
                Argument.of("withMergeRequestsEnabled", TYPE_BOOLEAN, filter.withMergeRequestsEnabled()),
                Argument.of("archived", "ProjectArchived", filter.archived(), GitLabProjectArchived::value),
                Argument.of("minAccessLevel", "AccessLevelEnum", filter.minAccessLevel(), GitLabAccessLevelEnum::value),
                Argument.of("programmingLanguageName", TYPE_STRING, filter.programmingLanguageName()),
                Argument.of("trending", TYPE_BOOLEAN, filter.trending()),
                Argument.of("aimedForDeletion", TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("notAimedForDeletion", TYPE_BOOLEAN, filter.notAimedForDeletion()),
                Argument.of("markedForDeletionOn", "Date", filter.markedForDeletionOn()),
                Argument.of("active", TYPE_BOOLEAN, filter.active()),
                Argument.of(
                        "visibilityLevel",
                        "VisibilityLevelsEnum",
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("lastRepositoryCheckFailed", TYPE_BOOLEAN, filter.lastRepositoryCheckFailed()),
                Argument.of("includeHidden", TYPE_BOOLEAN, filter.includeHidden()),
                Argument.of(
                        "duoLicensedFeature",
                        "DuoLicensedFeature",
                        filter.duoLicensedFeature(),
                        GitLabDuoLicensedFeature::value),
                Argument.of("includeLinkedGroup", TYPE_BOOLEAN, filter.includeLinkedGroup()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return projects(
                paging, GitLabOrganizationProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String rootPath() {
        return cursor.requiredScalar("rootPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityMetrics(
            final GitLabOrganizationSecurityMetricsFilter filter,
            final Function<GitLabSecurityMetricsSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "securityMetrics",
                child -> selection.apply(new GitLabSecurityMetricsSelectorImpl(child)),
                Argument.of("projectId", TYPE_ID_NON_NULL_LIST, filter.projectId()),
                Argument.of(
                        "reportType",
                        "[VulnerabilityReportType!]",
                        filter.reportType(),
                        GitLabVulnerabilityReportType::value),
                Argument.of(
                        "securityAttributesFilters",
                        "[AttributeFilterInput!]",
                        filter.securityAttributesFilters(),
                        GitLabAttributeFilterInput::toVariable),
                Argument.of("trackedRefIds", "[SecurityProjectTrackedContextID!]", filter.trackedRefIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityMetrics(
            final Function<GitLabSecurityMetricsSelector, R> selection) {
        return securityMetrics(
                GitLabOrganizationSecurityMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityTrackedContextQuota(
            final Function<GitLabSecurityTrackedContextQuotaSelector, R> selection) {
        return cursor.object(
                "securityTrackedContextQuota",
                child -> selection.apply(new GitLabSecurityTrackedContextQuotaSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant softDeletedAt() {
        return cursor.scalar("softDeletedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabOrganizationState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabOrganizationState::of, GitLabOrganizationState.UNCONFIRMED));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabOrganizationPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabOrganizationPermissionsSelectorImpl(child)));
    }

    @Override
    public String uuid() {
        return cursor.requiredScalar("uuid", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabOrganizationVisibility visibility() {
        return cursor.scalar(
                "visibility", LeafType.ofEnum(GitLabOrganizationVisibility::of, GitLabOrganizationVisibility.PRIVATE));
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemSettings(
            final Function<GitLabWorkItemSettingsSelector, R> selection) {
        return cursor.object(
                "workItemSettings", child -> selection.apply(new GitLabWorkItemSettingsSelectorImpl(child)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workItemTypes(
            final Paging paging,
            final GitLabOrganizationWorkItemTypesFilter filter,
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemTypes",
                child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAME, "IssueType", filter.name(), GitLabIssueType::value),
                Argument.of("onlyAvailable", TYPE_BOOLEAN, filter.onlyAvailable()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemTypes(
            final Paging paging, final Function<GitLabWorkItemTypeSelector, R> selection) {
        return workItemTypes(
                paging, GitLabOrganizationWorkItemTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspacesClusterAgents(
            final GitLabOrganizationClusterAgentFilter filter,
            final Paging paging,
            final Function<GitLabClusterAgentSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "workspacesClusterAgents",
                child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_FILTER,
                        "OrganizationClusterAgentFilter!",
                        filter,
                        GitLabOrganizationClusterAgentFilter::value));
    }
}
