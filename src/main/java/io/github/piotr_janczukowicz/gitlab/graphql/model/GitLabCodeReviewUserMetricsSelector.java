package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCodeReviewUserMetricsSelector {

    @Nullable Integer approveMergeRequestDuoCodeReviewEventCount();

    @Nullable Integer assignDuoSuggestedReviewerEventCount();

    @Nullable Integer createDuoSuggestedReviewersEventCount();

    @Nullable Integer encounterDuoCodeReviewErrorDuringReviewEventCount();

    @Nullable Integer excludedFilesFromDuoCodeReviewEventCount();

    @Nullable Integer findNoIssuesDuoCodeReviewAfterReviewEventCount();

    @Nullable Integer findNothingToReviewDuoCodeReviewOnMrEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer postCommentDuoCodeReviewOnDiffEventCount();

    @Nullable Integer publishDuoCodeReviewCommentsEventCount();

    @Nullable Integer reactThumbsDownOnDuoCodeReviewCommentEventCount();

    @Nullable Integer reactThumbsUpOnDuoCodeReviewCommentEventCount();

    @Nullable Integer requestReviewDuoCodeReviewOnMrByAuthorEventCount();

    @Nullable Integer requestReviewDuoCodeReviewOnMrByNonAuthorEventCount();

    @Nullable Integer totalEventCount();
}
