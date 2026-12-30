package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildFailureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactoryTriggersBuildSelectorImpl implements GitLabDapFactoryTriggersBuildSelector {

    private final Cursor cursor;

    GitLabDapFactoryTriggersBuildSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> failures(
            final Function<GitLabDapFactoryTriggersBuildFailureSelector, R> selection) {
        return cursor.requiredList(
                "failures", child -> selection.apply(new GitLabDapFactoryTriggersBuildFailureSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public boolean retrying() {
        return cursor.requiredScalar("retrying", LeafType.BOOLEAN);
    }

    @Override
    public GitLabDapFactoryTriggersBuildStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabDapFactoryTriggersBuildStatus::of, GitLabDapFactoryTriggersBuildStatus.APPLIED));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
