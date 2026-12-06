package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicAddIssuePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabEpicAddIssuePayloadSelectorImpl implements GitLabEpicAddIssuePayloadSelector {

    private final Cursor cursor;

    GitLabEpicAddIssuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epic(final Function<GitLabEpicSelector, R> selection) {
        return cursor.object("epic", child -> selection.apply(new GitLabEpicSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epicIssue(final Function<GitLabEpicIssueSelector, R> selection) {
        return cursor.object("epicIssue", child -> selection.apply(new GitLabEpicIssueSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
