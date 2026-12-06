package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSessionArtifactSelector;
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

final class GitLabDuoWorkflowSessionArtifactSelectorImpl implements GitLabDuoWorkflowSessionArtifactSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowSessionArtifactSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String agentType() {
        return cursor.scalar("agentType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> auditEvents(
            final Paging paging, final Function<GitLabAiAuditEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "auditEvents",
                child -> selection.apply(new GitLabAiAuditEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int auditEventsCount() {
        return cursor.requiredScalar("auditEventsCount", LeafType.INT);
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public @Nullable String downloadPath() {
        return cursor.scalar("downloadPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R triggeredBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("triggeredBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public Instant workflowCreatedAt() {
        return cursor.requiredScalar("workflowCreatedAt", LeafType.INSTANT);
    }

    @Override
    public String workflowDefinition() {
        return cursor.requiredScalar("workflowDefinition", LeafType.STRING);
    }
}
