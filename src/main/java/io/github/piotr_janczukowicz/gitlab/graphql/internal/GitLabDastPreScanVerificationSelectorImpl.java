package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastPreScanVerificationSelectorImpl implements GitLabDastPreScanVerificationSelector {

    private final Cursor cursor;

    GitLabDastPreScanVerificationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> preScanVerificationSteps(
            final Function<GitLabDastPreScanVerificationStepSelector, R> selection) {
        return cursor.list(
                "preScanVerificationSteps",
                child -> selection.apply(new GitLabDastPreScanVerificationStepSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabDastPreScanVerificationStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabDastPreScanVerificationStatus::of, GitLabDastPreScanVerificationStatus.RUNNING));
    }

    @Override
    public boolean valid() {
        return cursor.requiredScalar("valid", LeafType.BOOLEAN);
    }
}
