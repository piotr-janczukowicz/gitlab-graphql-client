package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryReferrerSelector {

    @Nullable String artifactType();

    @Nullable String digest();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabContainerRepositoryTagPermissionsSelector, R> selection);
}
