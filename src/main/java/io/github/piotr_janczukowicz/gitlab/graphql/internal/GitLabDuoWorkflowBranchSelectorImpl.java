package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowBranchSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowBranchSelectorImpl implements GitLabDuoWorkflowBranchSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowBranchSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String forkThreadTs() {
        return cursor.scalar("forkThreadTs", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> messages(final Function<GitLabDuoMessageSelector, R> selection) {
        return cursor.requiredList("messages", child -> selection.apply(new GitLabDuoMessageSelectorImpl(child)));
    }
}
