package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabConanFileMetadataSelector {

    GitLabConanMetadatumFileTypeEnum conanFileType();

    @Nullable String conanPackageReference();

    Instant createdAt();

    String id();

    @Nullable String packageRevision();

    String recipeRevision();

    Instant updatedAt();
}
