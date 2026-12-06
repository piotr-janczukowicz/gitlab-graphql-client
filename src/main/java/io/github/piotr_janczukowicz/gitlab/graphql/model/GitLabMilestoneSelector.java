package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMilestoneSelector {

    Instant createdAt();

    @Nullable String description();

    @Nullable Instant dueDate();

    boolean expired();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    boolean groupMilestone();

    String id();

    String iid();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    boolean projectMilestone();

    <R extends @Nullable Object> Connection<R> releases(Paging paging, Function<GitLabReleaseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R report(
            GitLabMilestoneReportFilter filter, Function<GitLabTimeboxReportSelector, R> selection);

    <R extends @Nullable Object> @Nullable R report(Function<GitLabTimeboxReportSelector, R> selection);

    @Nullable Instant startDate();

    GitLabMilestoneStateEnum state();

    <R extends @Nullable Object> @Nullable R stats(Function<GitLabMilestoneStatsSelector, R> selection);

    boolean subgroupMilestone();

    String title();

    boolean upcoming();

    Instant updatedAt();

    String webPath();
}
