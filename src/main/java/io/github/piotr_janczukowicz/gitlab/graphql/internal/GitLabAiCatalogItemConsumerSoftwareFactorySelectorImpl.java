package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSoftwareFactorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl
        implements GitLabAiCatalogItemConsumerSoftwareFactorySelector {

    private final Cursor cursor;

    GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean definitionUpdateAvailable() {
        return cursor.requiredScalar("definitionUpdateAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastTriggersBuild(
            final Function<GitLabDapFactoryTriggersBuildSelector, R> selection) {
        return cursor.object(
                "lastTriggersBuild", child -> selection.apply(new GitLabDapFactoryTriggersBuildSelectorImpl(child)));
    }

    @Override
    public boolean mustUpdate() {
        return cursor.requiredScalar("mustUpdate", LeafType.BOOLEAN);
    }

    @Override
    public boolean newerVersionAvailable() {
        return cursor.requiredScalar("newerVersionAvailable", LeafType.BOOLEAN);
    }
}
