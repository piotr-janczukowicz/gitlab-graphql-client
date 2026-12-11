package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryStageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl
        implements GitLabAiCatalogSoftwareFactoryConfigurationSelector {

    private final Cursor cursor;

    GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer definitionVersion() {
        return cursor.scalar("definitionVersion", LeafType.INT);
    }

    @Override
    public @Nullable Integer maxFixRuns() {
        return cursor.scalar("maxFixRuns", LeafType.INT);
    }

    @Override
    public @Nullable String planApprovedStatus() {
        return cursor.scalar("planApprovedStatus", LeafType.STRING);
    }

    @Override
    public @Nullable String reviewer() {
        return cursor.scalar("reviewer", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> stages(
            final Function<GitLabAiCatalogSoftwareFactoryStageSelector, R> selection) {
        return cursor.requiredList(
                "stages", child -> selection.apply(new GitLabAiCatalogSoftwareFactoryStageSelectorImpl(child)));
    }
}
