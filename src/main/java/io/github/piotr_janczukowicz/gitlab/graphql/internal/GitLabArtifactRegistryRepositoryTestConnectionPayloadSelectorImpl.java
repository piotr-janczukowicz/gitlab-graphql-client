package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryTestConnectionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImpl
        implements GitLabArtifactRegistryRepositoryTestConnectionPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable Integer httpStatus() {
        return cursor.scalar("httpStatus", LeafType.INT);
    }

    @Override
    public @Nullable Instant lastHealthCheckedAt() {
        return cursor.scalar("lastHealthCheckedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabArtifactRegistryHealthStatus lastHealthStatus() {
        return cursor.scalar(
                "lastHealthStatus",
                LeafType.ofEnum(GitLabArtifactRegistryHealthStatus::of, GitLabArtifactRegistryHealthStatus.UNKNOWN));
    }

    @Override
    public @Nullable Boolean passed() {
        return cursor.scalar("passed", LeafType.BOOLEAN);
    }
}
