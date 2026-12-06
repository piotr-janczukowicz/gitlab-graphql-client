package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentDriverBindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceEnvironmentHealthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdEnvironmentSelectorImpl implements GitLabCdEnvironmentSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabCdEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> applications(
            final Paging paging, final Function<GitLabCdEnvironmentApplicationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "applications",
                child -> selection.apply(new GitLabCdEnvironmentApplicationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int applicationsCount() {
        return cursor.requiredScalar("applicationsCount", LeafType.INT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> environmentDriverBindings(
            final Paging paging, final Function<GitLabCdEnvironmentDriverBindingSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "environmentDriverBindings",
                child -> selection.apply(new GitLabCdEnvironmentDriverBindingSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable GitLabCdServiceHealth healthStatus() {
        return cursor.scalar("healthStatus", LeafType.ofEnum(GitLabCdServiceHealth::of, GitLabCdServiceHealth.UNKNOWN));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestFinishedRolloutEnvironment(
            final Function<GitLabCdRolloutEnvironmentSelector, R> selection) {
        return cursor.object(
                "latestFinishedRolloutEnvironment",
                child -> selection.apply(new GitLabCdRolloutEnvironmentSelectorImpl(child)));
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
    public <R extends @Nullable Object> Connection<R> rolloutEnvironments(
            final Paging paging, final Function<GitLabCdRolloutEnvironmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "rolloutEnvironments",
                child -> selection.apply(new GitLabCdRolloutEnvironmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> serviceEnvironmentHealths(
            final Paging paging, final Function<GitLabCdServiceEnvironmentHealthSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "serviceEnvironmentHealths",
                child -> selection.apply(new GitLabCdServiceEnvironmentHealthSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int servicesCount() {
        return cursor.requiredScalar("servicesCount", LeafType.INT);
    }

    @Override
    public GitLabCdEnvironmentTier tier() {
        return cursor.requiredScalar(
                "tier", LeafType.ofEnum(GitLabCdEnvironmentTier::of, GitLabCdEnvironmentTier.DEVELOPMENT));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
