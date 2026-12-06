package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationRolloutsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationRolloutsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationServicesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationServicesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationVersionSetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationVersionSetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationSelectorImpl implements GitLabCdApplicationSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";
    private static final String SEARCH = "search";

    private final Cursor cursor;

    GitLabCdApplicationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> applicationFlowDefinitions(
            final Paging paging, final Function<GitLabCdApplicationFlowDefinitionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "applicationFlowDefinitions",
                child -> selection.apply(new GitLabCdApplicationFlowDefinitionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging, final Function<GitLabCdDeploymentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "deployments",
                child -> selection.apply(new GitLabCdDeploymentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> environments(
            final Paging paging, final Function<GitLabCdEnvironmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "environments",
                child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable GitLabCdServiceHealth health() {
        return cursor.scalar("health", LeafType.ofEnum(GitLabCdServiceHealth::of, GitLabCdServiceHealth.UNKNOWN));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastDeployedAt() {
        return cursor.scalar("lastDeployedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> links(
            final Paging paging, final Function<GitLabCdApplicationLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "links",
                child -> selection.apply(new GitLabCdApplicationLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitLabOrganizationSelector, R> selection) {
        return cursor.object("organization", child -> selection.apply(new GitLabOrganizationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rollouts(
            final Paging paging,
            final GitLabCdApplicationRolloutsFilter filter,
            final Function<GitLabCdRolloutSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "rollouts",
                child -> selection.apply(new GitLabCdRolloutSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("statuses", "[CdRolloutStatus!]", filter.statuses(), GitLabCdRolloutStatus::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rollouts(
            final Paging paging, final Function<GitLabCdRolloutSelector, R> selection) {
        return rollouts(
                paging, GitLabCdApplicationRolloutsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> services(
            final Paging paging,
            final GitLabCdApplicationServicesFilter filter,
            final Function<GitLabCdServiceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "services",
                child -> selection.apply(new GitLabCdServiceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> services(
            final Paging paging, final Function<GitLabCdServiceSelector, R> selection) {
        return services(
                paging, GitLabCdApplicationServicesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable GitLabCdApplicationStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabCdApplicationStatus::of, GitLabCdApplicationStatus.HEALTHY));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userPermissions(
            final Function<GitLabCdApplicationPermissionsSelector, R> selection) {
        return cursor.object(
                "userPermissions", child -> selection.apply(new GitLabCdApplicationPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versionSets(
            final Paging paging,
            final GitLabCdApplicationVersionSetsFilter filter,
            final Function<GitLabCdVersionSetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "versionSets",
                child -> selection.apply(new GitLabCdVersionSetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("statuses", "[CdVersionSetStatus!]", filter.statuses(), GitLabCdVersionSetStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versionSets(
            final Paging paging, final Function<GitLabCdVersionSetSelector, R> selection) {
        return versionSets(
                paging, GitLabCdApplicationVersionSetsFilterBuilder.builder().build(), selection);
    }
}
