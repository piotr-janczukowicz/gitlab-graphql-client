package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneReportFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneReportFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMilestoneSelectorImpl implements GitLabMilestoneSelector {

    private final Cursor cursor;

    GitLabMilestoneSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable Instant dueDate() {
        return cursor.scalar("dueDate", LeafType.INSTANT);
    }

    @Override
    public boolean expired() {
        return cursor.requiredScalar("expired", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public boolean groupMilestone() {
        return cursor.requiredScalar("groupMilestone", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean projectMilestone() {
        return cursor.requiredScalar("projectMilestone", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> releases(
            final Paging paging, final Function<GitLabReleaseSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "releases",
                child -> selection.apply(new GitLabReleaseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(
            final GitLabMilestoneReportFilter filter, final Function<GitLabTimeboxReportSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "report",
                child -> selection.apply(new GitLabTimeboxReportSelectorImpl(child)),
                Argument.of("fullPath", "String", filter.fullPath()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(final Function<GitLabTimeboxReportSelector, R> selection) {
        return report(GitLabMilestoneReportFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant startDate() {
        return cursor.scalar("startDate", LeafType.INSTANT);
    }

    @Override
    public GitLabMilestoneStateEnum state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabMilestoneStateEnum::of, GitLabMilestoneStateEnum.ACTIVE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stats(final Function<GitLabMilestoneStatsSelector, R> selection) {
        return cursor.object("stats", child -> selection.apply(new GitLabMilestoneStatsSelectorImpl(child)));
    }

    @Override
    public boolean subgroupMilestone() {
        return cursor.requiredScalar("subgroupMilestone", LeafType.BOOLEAN);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public boolean upcoming() {
        return cursor.requiredScalar("upcoming", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }
}
