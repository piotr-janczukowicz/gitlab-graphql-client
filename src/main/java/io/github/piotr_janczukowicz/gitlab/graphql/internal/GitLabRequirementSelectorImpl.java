package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementTestReportsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementTestReportsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRequirementSelectorImpl implements GitLabRequirementSelector {

    private final Cursor cursor;

    GitLabRequirementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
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
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated(since = "15.8")
    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean lastTestReportManuallyCreated() {
        return cursor.scalar("lastTestReportManuallyCreated", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabTestReportState lastTestReportState() {
        return cursor.scalar(
                "lastTestReportState", LeafType.ofEnum(GitLabTestReportState::of, GitLabTestReportState.PASSED));
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public GitLabRequirementState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabRequirementState::of, GitLabRequirementState.OPENED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> testReports(
            final Paging paging,
            final GitLabRequirementTestReportsFilter filter,
            final Function<GitLabTestReportSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "testReports",
                child -> selection.apply(new GitLabTestReportSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("sort", "Sort", filter.sort(), GitLabSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> testReports(
            final Paging paging, final Function<GitLabTestReportSelector, R> selection) {
        return testReports(
                paging, GitLabRequirementTestReportsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleHtml() {
        return cursor.scalar("titleHtml", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabRequirementPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabRequirementPermissionsSelectorImpl(child)));
    }

    @Override
    public String workItemIid() {
        return cursor.requiredScalar("workItemIid", LeafType.STRING);
    }
}
