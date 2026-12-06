package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeReviewMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approveMergeRequestDuoCodeReviewEventCount\":1" + ","
            + "\"assignDuoSuggestedReviewerEventCount\":1" + "," + "\"createDuoSuggestedReviewersEventCount\":1" + ","
            + "\"encounterDuoCodeReviewErrorDuringReviewEventCount\":1" + ","
            + "\"excludedFilesFromDuoCodeReviewEventCount\":1" + ","
            + "\"findNoIssuesDuoCodeReviewAfterReviewEventCount\":1" + ","
            + "\"findNothingToReviewDuoCodeReviewOnMrEventCount\":1" + ","
            + "\"postCommentDuoCodeReviewOnDiffEventCount\":1" + "," + "\"publishDuoCodeReviewCommentsEventCount\":1"
            + "," + "\"reactThumbsDownOnDuoCodeReviewCommentEventCount\":1" + ","
            + "\"reactThumbsUpOnDuoCodeReviewCommentEventCount\":1" + ","
            + "\"requestReviewDuoCodeReviewOnMrByAuthorEventCount\":1" + ","
            + "\"requestReviewDuoCodeReviewOnMrByNonAuthorEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCodeReviewMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approveMergeRequestDuoCodeReviewEventCount());
        values.add(selector.assignDuoSuggestedReviewerEventCount());
        values.add(selector.createDuoSuggestedReviewersEventCount());
        values.add(selector.encounterDuoCodeReviewErrorDuringReviewEventCount());
        values.add(selector.excludedFilesFromDuoCodeReviewEventCount());
        values.add(selector.findNoIssuesDuoCodeReviewAfterReviewEventCount());
        values.add(selector.findNothingToReviewDuoCodeReviewOnMrEventCount());
        values.add(selector.postCommentDuoCodeReviewOnDiffEventCount());
        values.add(selector.publishDuoCodeReviewCommentsEventCount());
        values.add(selector.reactThumbsDownOnDuoCodeReviewCommentEventCount());
        values.add(selector.reactThumbsUpOnDuoCodeReviewCommentEventCount());
        values.add(selector.requestReviewDuoCodeReviewOnMrByAuthorEventCount());
        values.add(selector.requestReviewDuoCodeReviewOnMrByNonAuthorEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeReviewMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeReviewMetricsSelectorImpl::new,
                GitLabCodeReviewMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);
    }
}
