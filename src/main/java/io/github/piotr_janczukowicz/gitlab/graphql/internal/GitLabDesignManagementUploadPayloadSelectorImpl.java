package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignManagementUploadPayloadSelectorImpl implements GitLabDesignManagementUploadPayloadSelector {

    private final Cursor cursor;

    GitLabDesignManagementUploadPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> designs(final Function<GitLabDesignSelector, R> selection) {
        return cursor.requiredList("designs", child -> selection.apply(new GitLabDesignSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> skippedDesigns(final Function<GitLabDesignSelector, R> selection) {
        return cursor.requiredList("skippedDesigns", child -> selection.apply(new GitLabDesignSelectorImpl(child)));
    }
}
