package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentActivityEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentAuthorizationUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentWorkspacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConnectedAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityContainerImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspacesAgentConfigSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentSelectorImpl implements GitLabClusterAgentSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabClusterAgentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> activityEvents(
            final Paging paging, final Function<GitLabClusterAgentActivityEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "activityEvents",
                child -> selection.apply(new GitLabClusterAgentActivityEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> connections(
            final Paging paging, final Function<GitLabConnectedAgentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "connections",
                child -> selection.apply(new GitLabConnectedAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean isReceptive() {
        return cursor.scalar("isReceptive", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tokens(
            final Paging paging, final Function<GitLabClusterAgentTokenSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "tokens",
                child -> selection.apply(new GitLabClusterAgentTokenSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> urlConfigurations(
            final Paging paging, final Function<GitLabClusterAgentUrlConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "urlConfigurations",
                child -> selection.apply(new GitLabClusterAgentUrlConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userAccessAuthorizations(
            final Function<GitLabClusterAgentAuthorizationUserAccessSelector, R> selection) {
        return cursor.object(
                "userAccessAuthorizations",
                child -> selection.apply(new GitLabClusterAgentAuthorizationUserAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityImages(
            final Paging paging, final Function<GitLabVulnerabilityContainerImageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "vulnerabilityImages",
                child -> selection.apply(new GitLabVulnerabilityContainerImageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging,
            final GitLabClusterAgentWorkspacesFilter filter,
            final Function<GitLabWorkspaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "workspaces",
                child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ids", "[RemoteDevelopmentWorkspaceID!]", filter.ids()),
                Argument.of("projectIds", "[ProjectID!]", filter.projectIds()),
                Argument.of("actualStates", "[String!]", filter.actualStates()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging, final Function<GitLabWorkspaceSelector, R> selection) {
        return workspaces(
                paging, GitLabClusterAgentWorkspacesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workspacesAgentConfig(
            final Function<GitLabWorkspacesAgentConfigSelector, R> selection) {
        return cursor.object(
                "workspacesAgentConfig", child -> selection.apply(new GitLabWorkspacesAgentConfigSelectorImpl(child)));
    }
}
