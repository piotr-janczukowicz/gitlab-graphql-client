package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabUserStatusSelectorImpl implements GitLabUserStatusSelector {

    private final Cursor cursor;

    GitLabUserStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAvailabilityEnum availability() {
        return cursor.requiredScalar(
                "availability", LeafType.ofEnum(GitLabAvailabilityEnum::of, GitLabAvailabilityEnum.NOT_SET));
    }

    @Override
    public @Nullable Instant clearStatusAt() {
        return cursor.scalar("clearStatusAt", LeafType.INSTANT);
    }

    @Override
    public boolean disabledForDuoUsage() {
        return cursor.requiredScalar("disabledForDuoUsage", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String disabledForDuoUsageReason() {
        return cursor.scalar("disabledForDuoUsageReason", LeafType.STRING);
    }

    @Override
    public @Nullable String emoji() {
        return cursor.scalar("emoji", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String messageHtml() {
        return cursor.scalar("messageHtml", LeafType.STRING);
    }
}
