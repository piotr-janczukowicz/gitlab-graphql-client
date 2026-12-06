package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryDetailedErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorFrequencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorTagsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSentryDetailedErrorSelectorImpl implements GitLabSentryDetailedErrorSelector {

    private final Cursor cursor;

    GitLabSentryDetailedErrorSelectorImpl(final Cursor cursor) {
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
    public String externalBaseUrl() {
        return cursor.requiredScalar("externalBaseUrl", LeafType.STRING);
    }

    @Override
    public String externalUrl() {
        return cursor.requiredScalar("externalUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String firstReleaseLastCommit() {
        return cursor.scalar("firstReleaseLastCommit", LeafType.STRING);
    }

    @Override
    public @Nullable String firstReleaseShortVersion() {
        return cursor.scalar("firstReleaseShortVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String firstReleaseVersion() {
        return cursor.scalar("firstReleaseVersion", LeafType.STRING);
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
    public @Nullable String gitlabCommit() {
        return cursor.scalar("gitlabCommit", LeafType.STRING);
    }

    @Override
    public @Nullable String gitlabCommitPath() {
        return cursor.scalar("gitlabCommitPath", LeafType.STRING);
    }

    @Override
    public @Nullable String gitlabIssuePath() {
        return cursor.scalar("gitlabIssuePath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean integrated() {
        return cursor.scalar("integrated", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String lastReleaseLastCommit() {
        return cursor.scalar("lastReleaseLastCommit", LeafType.STRING);
    }

    @Override
    public @Nullable String lastReleaseShortVersion() {
        return cursor.scalar("lastReleaseShortVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String lastReleaseVersion() {
        return cursor.scalar("lastReleaseVersion", LeafType.STRING);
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
    public <R extends @Nullable Object> R tags(final Function<GitLabSentryErrorTagsSelector, R> selection) {
        return cursor.requiredObject("tags", child -> selection.apply(new GitLabSentryErrorTagsSelectorImpl(child)));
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
