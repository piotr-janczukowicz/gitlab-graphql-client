package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabQuickActionCommandSelectorImpl implements GitLabQuickActionCommandSelector {

    private final Cursor cursor;

    GitLabQuickActionCommandSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> aliases() {
        return cursor.requiredScalarList("aliases", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String icon() {
        return cursor.scalar("icon", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> params() {
        return cursor.requiredScalarList("params", LeafType.STRING);
    }

    @Override
    public @Nullable String warning() {
        return cursor.scalar("warning", LeafType.STRING);
    }
}
