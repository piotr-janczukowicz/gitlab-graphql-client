package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestAnnotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestPlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryManifestDetailsSelectorImpl implements GitLabArtifactRegistryManifestDetailsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryManifestDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> annotations(
            final Function<GitLabArtifactRegistryManifestAnnotationSelector, R> selection) {
        return cursor.list(
                "annotations",
                child -> selection.apply(new GitLabArtifactRegistryManifestAnnotationSelectorImpl(child)));
    }

    @Override
    public @Nullable String architecture() {
        return cursor.scalar("architecture", LeafType.STRING);
    }

    @Override
    public @Nullable String artifactType() {
        return cursor.scalar("artifactType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> children(
            final Function<GitLabArtifactRegistryManifestPlatformSelector, R> selection) {
        return cursor.list(
                "children", child -> selection.apply(new GitLabArtifactRegistryManifestPlatformSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer childrenCount() {
        return cursor.scalar("childrenCount", LeafType.INT);
    }

    @Override
    public @Nullable String commitPath() {
        return cursor.scalar("commitPath", LeafType.STRING);
    }

    @Override
    public @Nullable String commitSha() {
        return cursor.scalar("commitSha", LeafType.STRING);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String digest() {
        return cursor.requiredScalar("digest", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R job(final Function<GitLabCiJobSelector, R> selection) {
        return cursor.object("job", child -> selection.apply(new GitLabCiJobSelectorImpl(child)));
    }

    @Override
    public String mediaType() {
        return cursor.requiredScalar("mediaType", LeafType.STRING);
    }

    @Override
    public @Nullable String os() {
        return cursor.scalar("os", LeafType.STRING);
    }

    @Override
    public @Nullable String osVariant() {
        return cursor.scalar("osVariant", LeafType.STRING);
    }

    @Override
    public List<String> parentDigests() {
        return cursor.scalarList("parentDigests", LeafType.STRING);
    }

    @Override
    public @Nullable Integer parentsCount() {
        return cursor.scalar("parentsCount", LeafType.INT);
    }

    @Override
    public @Nullable String payload() {
        return cursor.scalar("payload", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> referrers(
            final Paging paging, final Function<GitLabArtifactRegistryManifestSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "referrers",
                child -> selection.apply(new GitLabArtifactRegistryManifestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer referrersCount() {
        return cursor.scalar("referrersCount", LeafType.INT);
    }

    @Override
    public BigInteger size() {
        return cursor.requiredScalar("size", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable String subjectDigest() {
        return cursor.scalar("subjectDigest", LeafType.STRING);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public @Nullable Integer tagsCount() {
        return cursor.scalar("tagsCount", LeafType.INT);
    }
}
