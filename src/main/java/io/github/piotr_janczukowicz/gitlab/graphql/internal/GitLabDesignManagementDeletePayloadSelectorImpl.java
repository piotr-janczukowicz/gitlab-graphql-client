package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignManagementDeletePayloadSelectorImpl implements GitLabDesignManagementDeletePayloadSelector {

    private final Cursor cursor;

    GitLabDesignManagementDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(final Function<GitLabDesignVersionSelector, R> selection) {
        return cursor.object("version", child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)));
    }
}
