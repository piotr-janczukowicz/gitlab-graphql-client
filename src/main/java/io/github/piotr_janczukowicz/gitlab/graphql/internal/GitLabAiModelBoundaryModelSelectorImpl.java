package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelBoundaryModelSelectorImpl implements GitLabAiModelBoundaryModelSelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String baseModel() {
        return cursor.requiredScalar("baseModel", LeafType.STRING);
    }

    @Override
    public @Nullable String cost() {
        return cursor.scalar("cost", LeafType.STRING);
    }

    @Override
    public @Nullable String developer() {
        return cursor.scalar("developer", LeafType.STRING);
    }

    @Override
    public @Nullable String developerCountry() {
        return cursor.scalar("developerCountry", LeafType.STRING);
    }

    @Override
    public @Nullable String family() {
        return cursor.scalar("family", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> providers() {
        return cursor.requiredScalarList("providers", LeafType.STRING);
    }

    @Override
    public @Nullable String rule() {
        return cursor.scalar("rule", LeafType.STRING);
    }

    @Override
    public @Nullable String setBy() {
        return cursor.scalar("setBy", LeafType.STRING);
    }

    @Override
    public GitLabAiModelBoundaryModelStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabAiModelBoundaryModelStatus::of, GitLabAiModelBoundaryModelStatus.ALLOWED));
    }
}
