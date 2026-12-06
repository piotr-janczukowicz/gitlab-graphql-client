package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanQuestionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemAgentPlanQuestionSelectorImpl implements GitLabWorkItemAgentPlanQuestionSelector {

    private final Cursor cursor;

    GitLabWorkItemAgentPlanQuestionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean answered() {
        return cursor.requiredScalar("answered", LeafType.BOOLEAN);
    }

    @Override
    public String discussionId() {
        return cursor.requiredScalar("discussionId", LeafType.STRING);
    }

    @Override
    public String noteId() {
        return cursor.requiredScalar("noteId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabNotePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabNotePermissionsSelectorImpl(child)));
    }
}
