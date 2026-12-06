package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityFeatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityScanFeatureSelectorImpl implements GitLabSecurityScanFeatureSelector {

    private final Cursor cursor;

    GitLabSecurityScanFeatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean available() {
        return cursor.requiredScalar("available", LeafType.BOOLEAN);
    }

    @Override
    public boolean canEnableByMergeRequest() {
        return cursor.requiredScalar("canEnableByMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean canUserConfigure() {
        return cursor.requiredScalar("canUserConfigure", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String configurationPath() {
        return cursor.scalar("configurationPath", LeafType.STRING);
    }

    @Override
    public boolean configured() {
        return cursor.requiredScalar("configured", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String metaInfoPath() {
        return cursor.scalar("metaInfoPath", LeafType.STRING);
    }

    @Override
    public boolean onDemandAvailable() {
        return cursor.requiredScalar("onDemandAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityFeatures(
            final Function<GitLabSecurityFeatureSelector, R> selection) {
        return cursor.object(
                "securityFeatures", child -> selection.apply(new GitLabSecurityFeatureSelectorImpl(child)));
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
