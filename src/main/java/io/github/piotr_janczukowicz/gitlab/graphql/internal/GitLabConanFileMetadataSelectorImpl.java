package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadatumFileTypeEnum;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabConanFileMetadataSelectorImpl implements GitLabConanFileMetadataSelector {

    private final Cursor cursor;

    GitLabConanFileMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabConanMetadatumFileTypeEnum conanFileType() {
        return cursor.requiredScalar(
                "conanFileType",
                LeafType.ofEnum(GitLabConanMetadatumFileTypeEnum::of, GitLabConanMetadatumFileTypeEnum.RECIPE_FILE));
    }

    @Override
    public @Nullable String conanPackageReference() {
        return cursor.scalar("conanPackageReference", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String packageRevision() {
        return cursor.scalar("packageRevision", LeafType.STRING);
    }

    @Override
    public String recipeRevision() {
        return cursor.requiredScalar("recipeRevision", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
