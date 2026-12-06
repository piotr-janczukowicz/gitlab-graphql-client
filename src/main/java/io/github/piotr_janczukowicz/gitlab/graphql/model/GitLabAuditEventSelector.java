package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAuditEventSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    @Nullable String details();

    @Nullable String entityId();

    @Nullable String entityPath();

    @Nullable String entityType();

    @Nullable String eventName();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    String id();

    @Nullable String ipAddress();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String targetDetails();

    @Nullable String targetId();

    @Nullable String targetType();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
