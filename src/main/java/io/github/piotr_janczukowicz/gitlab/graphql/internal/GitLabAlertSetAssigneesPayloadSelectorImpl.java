package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertSetAssigneesPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAlertSetAssigneesPayloadSelectorImpl implements GitLabAlertSetAssigneesPayloadSelector {

    private final Cursor cursor;

    GitLabAlertSetAssigneesPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R alert(
            final Function<GitLabAlertManagementAlertSelector, R> selection) {
        return cursor.object("alert", child -> selection.apply(new GitLabAlertManagementAlertSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R todo(final Function<GitLabTodoSelector, R> selection) {
        return cursor.object("todo", child -> selection.apply(new GitLabTodoSelectorImpl(child)));
    }
}
