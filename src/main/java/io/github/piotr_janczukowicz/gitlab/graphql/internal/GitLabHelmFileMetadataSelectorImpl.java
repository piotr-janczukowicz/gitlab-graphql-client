package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHelmFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmMetadataTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabHelmFileMetadataSelectorImpl implements GitLabHelmFileMetadataSelector {

    private final Cursor cursor;

    GitLabHelmFileMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String channel() {
        return cursor.requiredScalar("channel", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R metadata(final Function<GitLabPackageHelmMetadataTypeSelector, R> selection) {
        return cursor.requiredObject(
                "metadata", child -> selection.apply(new GitLabPackageHelmMetadataTypeSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
