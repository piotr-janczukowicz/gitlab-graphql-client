package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiAuditEventSelectorImpl implements GitLabAiAuditEventSelector {

    private final Cursor cursor;

    GitLabAiAuditEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> complianceViolations(
            final Function<GitLabProjectComplianceViolationSelector, R> selection) {
        return cursor.list(
                "complianceViolations",
                child -> selection.apply(new GitLabProjectComplianceViolationSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabJson details() {
        return cursor.scalar("details", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String eventName() {
        return cursor.scalar("eventName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R humanAuthor(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("humanAuthor", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String ipAddress() {
        return cursor.scalar("ipAddress", LeafType.STRING);
    }

    @Override
    public @Nullable String sessionId() {
        return cursor.scalar("sessionId", LeafType.STRING);
    }

    @Override
    public @Nullable String workflowId() {
        return cursor.scalar("workflowId", LeafType.STRING);
    }
}
