package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraImportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabJiraImportSelectorImpl implements GitLabJiraImportSelector {

    private final Cursor cursor;

    GitLabJiraImportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public int failedToImportCount() {
        return cursor.requiredScalar("failedToImportCount", LeafType.INT);
    }

    @Override
    public int importedIssuesCount() {
        return cursor.requiredScalar("importedIssuesCount", LeafType.INT);
    }

    @Override
    public String jiraProjectKey() {
        return cursor.requiredScalar("jiraProjectKey", LeafType.STRING);
    }

    @Override
    public @Nullable Instant scheduledAt() {
        return cursor.scalar("scheduledAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R scheduledBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("scheduledBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public int totalIssueCount() {
        return cursor.requiredScalar("totalIssueCount", LeafType.INT);
    }
}
