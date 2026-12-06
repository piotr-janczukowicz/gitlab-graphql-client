package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeReviewUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCodeReviewUserMetricsSelectorImpl implements GitLabCodeReviewUserMetricsSelector {

    private final Cursor cursor;

    GitLabCodeReviewUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer approveMergeRequestDuoCodeReviewEventCount() {
        return cursor.scalar("approveMergeRequestDuoCodeReviewEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer assignDuoSuggestedReviewerEventCount() {
        return cursor.scalar("assignDuoSuggestedReviewerEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer createDuoSuggestedReviewersEventCount() {
        return cursor.scalar("createDuoSuggestedReviewersEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer encounterDuoCodeReviewErrorDuringReviewEventCount() {
        return cursor.scalar("encounterDuoCodeReviewErrorDuringReviewEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer excludedFilesFromDuoCodeReviewEventCount() {
        return cursor.scalar("excludedFilesFromDuoCodeReviewEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer findNoIssuesDuoCodeReviewAfterReviewEventCount() {
        return cursor.scalar("findNoIssuesDuoCodeReviewAfterReviewEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer findNothingToReviewDuoCodeReviewOnMrEventCount() {
        return cursor.scalar("findNothingToReviewDuoCodeReviewOnMrEventCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer postCommentDuoCodeReviewOnDiffEventCount() {
        return cursor.scalar("postCommentDuoCodeReviewOnDiffEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer publishDuoCodeReviewCommentsEventCount() {
        return cursor.scalar("publishDuoCodeReviewCommentsEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer reactThumbsDownOnDuoCodeReviewCommentEventCount() {
        return cursor.scalar("reactThumbsDownOnDuoCodeReviewCommentEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer reactThumbsUpOnDuoCodeReviewCommentEventCount() {
        return cursor.scalar("reactThumbsUpOnDuoCodeReviewCommentEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer requestReviewDuoCodeReviewOnMrByAuthorEventCount() {
        return cursor.scalar("requestReviewDuoCodeReviewOnMrByAuthorEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer requestReviewDuoCodeReviewOnMrByNonAuthorEventCount() {
        return cursor.scalar("requestReviewDuoCodeReviewOnMrByNonAuthorEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }
}
