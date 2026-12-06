package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryTagSelector {

    @Nullable Instant createdAt();

    @Nullable String digest();

    String location();

    @Nullable String mediaType();

    String name();

    String path();

    <R extends @Nullable Object> @Nullable R protection(
            Function<GitLabContainerProtectionAccessLevelSelector, R> selection);

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> referrers(Function<GitLabContainerRepositoryReferrerSelector, R> selection);

    @Nullable String revision();

    @Nullable String shortRevision();

    @Nullable BigInteger totalSize();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabContainerRepositoryTagPermissionsSelector, R> selection);
}
