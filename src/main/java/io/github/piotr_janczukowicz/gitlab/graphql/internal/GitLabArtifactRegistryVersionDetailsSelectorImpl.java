package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionStatisticsSelector;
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

final class GitLabArtifactRegistryVersionDetailsSelectorImpl implements GitLabArtifactRegistryVersionDetailsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryVersionDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String architecture() {
        return cursor.scalar("architecture", LeafType.STRING);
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
    public @Nullable String component() {
        return cursor.scalar("component", LeafType.STRING);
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
    public List<String> distTags() {
        return cursor.requiredScalarList("distTags", LeafType.STRING);
    }

    @Override
    public @Nullable Integer epoch() {
        return cursor.scalar("epoch", LeafType.INT);
    }

    @Override
    public @Nullable String fileName() {
        return cursor.scalar("fileName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> files(
            final Paging paging, final Function<GitLabArtifactRegistryVersionFileSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "files",
                child -> selection.apply(new GitLabArtifactRegistryVersionFileSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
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
    public @Nullable String modH1() {
        return cursor.scalar("modH1", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String release() {
        return cursor.scalar("release", LeafType.STRING);
    }

    @Override
    public @Nullable String sha256() {
        return cursor.scalar("sha256", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger sizeBytes() {
        return cursor.scalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabArtifactRegistryVersionStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics", child -> selection.apply(new GitLabArtifactRegistryVersionStatisticsSelectorImpl(child)));
    }

    @Override
    public @Nullable String suite() {
        return cursor.scalar("suite", LeafType.STRING);
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }

    @Override
    public @Nullable String zipH1() {
        return cursor.scalar("zipH1", LeafType.STRING);
    }
}
