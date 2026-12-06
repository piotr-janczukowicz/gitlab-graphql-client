package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabWorkspaceVariableSelectorImpl implements GitLabWorkspaceVariableSelector {

    private final Cursor cursor;

    GitLabWorkspaceVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String key() {
        return cursor.scalar("key", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkspaceVariableType variableType() {
        return cursor.scalar(
                "variableType",
                LeafType.ofEnum(GitLabWorkspaceVariableType::of, GitLabWorkspaceVariableType.ENVIRONMENT));
    }
}
