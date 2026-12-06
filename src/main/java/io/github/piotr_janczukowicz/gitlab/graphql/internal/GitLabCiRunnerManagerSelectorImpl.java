package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerManagerSelectorImpl implements GitLabCiRunnerManagerSelector {

    private final Cursor cursor;

    GitLabCiRunnerManagerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String architectureName() {
        return cursor.scalar("architectureName", LeafType.STRING);
    }

    @Override
    public @Nullable Instant contactedAt() {
        return cursor.scalar("contactedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String executorName() {
        return cursor.scalar("executorName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String ipAddress() {
        return cursor.scalar("ipAddress", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiRunnerJobExecutionStatus jobExecutionStatus() {
        return cursor.scalar(
                "jobExecutionStatus",
                LeafType.ofEnum(GitLabCiRunnerJobExecutionStatus::of, GitLabCiRunnerJobExecutionStatus.IDLE));
    }

    @Override
    public @Nullable String platformName() {
        return cursor.scalar("platformName", LeafType.STRING);
    }

    @Override
    public @Nullable String revision() {
        return cursor.scalar("revision", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runner(final Function<GitLabCiRunnerSelector, R> selection) {
        return cursor.object("runner", child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)));
    }

    @Override
    public GitLabCiRunnerStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabCiRunnerStatus::of, GitLabCiRunnerStatus.ONLINE));
    }

    @Override
    public String systemId() {
        return cursor.requiredScalar("systemId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiRunnerUpgradeStatus upgradeStatus() {
        return cursor.scalar(
                "upgradeStatus", LeafType.ofEnum(GitLabCiRunnerUpgradeStatus::of, GitLabCiRunnerUpgradeStatus.INVALID));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
