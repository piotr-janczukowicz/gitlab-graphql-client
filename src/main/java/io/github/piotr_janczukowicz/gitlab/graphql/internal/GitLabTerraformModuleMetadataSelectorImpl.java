package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformModuleMetadataSelectorImpl implements GitLabTerraformModuleMetadataSelector {

    private final Cursor cursor;

    GitLabTerraformModuleMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R fields(
            final Function<GitLabTerraformModuleMetadataFieldsSelector, R> selection) {
        return cursor.requiredObject(
                "fields", child -> selection.apply(new GitLabTerraformModuleMetadataFieldsSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
