package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraImportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraImportStartPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabJiraImportStartPayloadSelectorImpl implements GitLabJiraImportStartPayloadSelector {

    private final Cursor cursor;

    GitLabJiraImportStartPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R jiraImport(final Function<GitLabJiraImportSelector, R> selection) {
        return cursor.object("jiraImport", child -> selection.apply(new GitLabJiraImportSelectorImpl(child)));
    }
}
