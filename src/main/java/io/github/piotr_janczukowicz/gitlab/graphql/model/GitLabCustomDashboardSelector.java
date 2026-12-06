package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomDashboardSelector {

    GitLabJson config();

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String description();

    String id();

    int lockVersion();

    String name();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> R organization(Function<GitLabOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String slug();

    boolean system();

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R updatedBy(Function<GitLabUserCoreSelector, R> selection);
}
