package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionScannerEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityExclusionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecurityExclusionSelectorImpl implements GitLabProjectSecurityExclusionSelector {

    private final Cursor cursor;

    GitLabProjectSecurityExclusionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabExclusionScannerEnum scanner() {
        return cursor.requiredScalar(
                "scanner",
                LeafType.ofEnum(GitLabExclusionScannerEnum::of, GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION));
    }

    @Override
    public GitLabExclusionTypeEnum type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabExclusionTypeEnum::of, GitLabExclusionTypeEnum.PATH));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
