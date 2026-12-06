package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceToolCallSelectorImpl implements GitLabAiGovernanceToolCallSelector {

    private final Cursor cursor;

    GitLabAiGovernanceToolCallSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabAiToolActionType actionType() {
        return cursor.scalar("actionType", LeafType.ofEnum(GitLabAiToolActionType::of, GitLabAiToolActionType.READ));
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public String toolName() {
        return cursor.requiredScalar("toolName", LeafType.STRING);
    }
}
