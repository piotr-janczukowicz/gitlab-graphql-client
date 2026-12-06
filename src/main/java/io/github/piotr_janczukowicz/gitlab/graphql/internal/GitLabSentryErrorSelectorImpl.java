package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorFrequencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSentryErrorSelectorImpl implements GitLabSentryErrorSelector {

    private final Cursor cursor;

    GitLabSentryErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public String culprit() {
        return cursor.requiredScalar("culprit", LeafType.STRING);
    }

    @Override
    public String externalUrl() {
        return cursor.requiredScalar("externalUrl", LeafType.STRING);
    }

    @Override
    public Instant firstSeen() {
        return cursor.requiredScalar("firstSeen", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> frequency(
            final Function<GitLabSentryErrorFrequencySelector, R> selection) {
        return cursor.requiredList(
                "frequency", child -> selection.apply(new GitLabSentryErrorFrequencySelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public Instant lastSeen() {
        return cursor.requiredScalar("lastSeen", LeafType.INSTANT);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public String sentryId() {
        return cursor.requiredScalar("sentryId", LeafType.STRING);
    }

    @Override
    public String sentryProjectId() {
        return cursor.requiredScalar("sentryProjectId", LeafType.STRING);
    }

    @Override
    public String sentryProjectName() {
        return cursor.requiredScalar("sentryProjectName", LeafType.STRING);
    }

    @Override
    public String sentryProjectSlug() {
        return cursor.requiredScalar("sentryProjectSlug", LeafType.STRING);
    }

    @Override
    public String shortId() {
        return cursor.requiredScalar("shortId", LeafType.STRING);
    }

    @Override
    public GitLabSentryErrorStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabSentryErrorStatus::of, GitLabSentryErrorStatus.RESOLVED));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }

    @Override
    public int userCount() {
        return cursor.requiredScalar("userCount", LeafType.INT);
    }
}
