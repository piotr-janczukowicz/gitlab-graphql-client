package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInheritedCiVariableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabInheritedCiVariableSelectorImpl implements GitLabInheritedCiVariableSelector {

    private final Cursor cursor;

    GitLabInheritedCiVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String environmentScope() {
        return cursor.scalar("environmentScope", LeafType.STRING);
    }

    @Override
    public @Nullable String groupCiCdSettingsPath() {
        return cursor.scalar("groupCiCdSettingsPath", LeafType.STRING);
    }

    @Override
    public @Nullable String groupName() {
        return cursor.scalar("groupName", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean hidden() {
        return cursor.scalar("hidden", LeafType.BOOLEAN);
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
    public @Nullable Boolean masked() {
        return cursor.scalar("masked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isProtected() {
        return cursor.scalar("protected", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean raw() {
        return cursor.scalar("raw", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabCiVariableType variableType() {
        return cursor.scalar("variableType", LeafType.ofEnum(GitLabCiVariableType::of, GitLabCiVariableType.ENV_VAR));
    }
}
