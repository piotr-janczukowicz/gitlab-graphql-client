package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionsStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabQuickActionsStatusSelectorImpl implements GitLabQuickActionsStatusSelector {

    private final Cursor cursor;

    GitLabQuickActionsStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> commandNames() {
        return cursor.scalarList("commandNames", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean commandsOnly() {
        return cursor.scalar("commandsOnly", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errorMessages() {
        return cursor.scalarList("errorMessages", LeafType.STRING);
    }

    @Override
    public List<String> messages() {
        return cursor.scalarList("messages", LeafType.STRING);
    }
}
