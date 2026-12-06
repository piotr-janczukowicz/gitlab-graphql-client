package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiManualVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiManualVariableSelectorImpl implements GitLabCiManualVariableSelector {

    private final Cursor cursor;

    GitLabCiManualVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "15.3")
    @Override
    public @Nullable String environmentScope() {
        return cursor.scalar("environmentScope", LeafType.STRING);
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
    public @Nullable Boolean raw() {
        return cursor.scalar("raw", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiVariableType variableType() {
        return cursor.scalar("variableType", LeafType.ofEnum(GitLabCiVariableType::of, GitLabCiVariableType.ENV_VAR));
    }
}
