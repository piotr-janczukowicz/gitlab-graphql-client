package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabCiFreezePeriodSelectorImpl implements GitLabCiFreezePeriodSelector {

    private final Cursor cursor;

    GitLabCiFreezePeriodSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String cronTimezone() {
        return cursor.scalar("cronTimezone", LeafType.STRING);
    }

    @Override
    public String endCron() {
        return cursor.requiredScalar("endCron", LeafType.STRING);
    }

    @Override
    public @Nullable Instant endTime() {
        return cursor.scalar("endTime", LeafType.INSTANT);
    }

    @Override
    public String startCron() {
        return cursor.requiredScalar("startCron", LeafType.STRING);
    }

    @Override
    public @Nullable Instant startTime() {
        return cursor.scalar("startTime", LeafType.INSTANT);
    }

    @Override
    public GitLabCiFreezePeriodStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabCiFreezePeriodStatus::of, GitLabCiFreezePeriodStatus.ACTIVE));
    }
}
