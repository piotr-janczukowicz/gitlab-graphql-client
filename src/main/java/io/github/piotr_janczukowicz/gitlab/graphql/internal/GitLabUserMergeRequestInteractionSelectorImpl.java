package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeReviewLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMergeRequestInteractionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserMergeRequestInteractionSelectorImpl implements GitLabUserMergeRequestInteractionSelector {

    private final Cursor cursor;

    GitLabUserMergeRequestInteractionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> applicableApprovalRules(
            final Function<GitLabApprovalRuleSelector, R> selection) {
        return cursor.list(
                "applicableApprovalRules", child -> selection.apply(new GitLabApprovalRuleSelectorImpl(child)));
    }

    @Override
    public boolean approved() {
        return cursor.requiredScalar("approved", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant approvedAt() {
        return cursor.scalar("approvedAt", LeafType.INSTANT);
    }

    @Override
    public boolean canMerge() {
        return cursor.requiredScalar("canMerge", LeafType.BOOLEAN);
    }

    @Override
    public boolean canUpdate() {
        return cursor.requiredScalar("canUpdate", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabDuoCodeReviewLevel duoCodeReviewLastLevel() {
        return cursor.scalar(
                "duoCodeReviewLastLevel", LeafType.ofEnum(GitLabDuoCodeReviewLevel::of, GitLabDuoCodeReviewLevel.LITE));
    }

    @Override
    public @Nullable GitLabMergeRequestReviewState reviewState() {
        return cursor.scalar(
                "reviewState",
                LeafType.ofEnum(GitLabMergeRequestReviewState::of, GitLabMergeRequestReviewState.UNREVIEWED));
    }

    @Override
    public boolean reviewed() {
        return cursor.requiredScalar("reviewed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
