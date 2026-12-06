package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigVariableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabCiConfigVariableSelectorImpl implements GitLabCiConfigVariableSelector {

    private final Cursor cursor;

    GitLabCiConfigVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String key() {
        return cursor.scalar("key", LeafType.STRING);
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }

    @Override
    public List<String> valueOptions() {
        return cursor.scalarList("valueOptions", LeafType.STRING);
    }
}
