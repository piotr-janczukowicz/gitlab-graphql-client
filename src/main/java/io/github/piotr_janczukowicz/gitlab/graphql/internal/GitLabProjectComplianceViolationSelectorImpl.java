package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectComplianceViolationSelectorImpl implements GitLabProjectComplianceViolationSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabProjectComplianceViolationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiAuditEvent(
            final Function<GitLabAiAuditEventSelector, R> selection) {
        return cursor.object("aiAuditEvent", child -> selection.apply(new GitLabAiAuditEventSelectorImpl(child)));
    }

    @Override
    public @Nullable String aiAuditEventId() {
        return cursor.scalar("aiAuditEventId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiGovernanceSession(
            final Function<GitLabAiGovernanceSessionSelector, R> selection) {
        return cursor.object(
                "aiGovernanceSession", child -> selection.apply(new GitLabAiGovernanceSessionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R auditEvent(final Function<GitLabAuditEventSelector, R> selection) {
        return cursor.requiredObject("auditEvent", child -> selection.apply(new GitLabAuditEventSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R complianceControl(
            final Function<GitLabComplianceRequirementsControlSelector, R> selection) {
        return cursor.requiredObject(
                "complianceControl",
                child -> selection.apply(new GitLabComplianceRequirementsControlSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitLabIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "issues",
                child -> selection.apply(new GitLabIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabProjectComplianceViolationNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filter", "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(
                paging,
                GitLabProjectComplianceViolationNotesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public GitLabComplianceViolationStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabComplianceViolationStatus::of, GitLabComplianceViolationStatus.DETECTED));
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
