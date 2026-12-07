package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeReviewLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserMergeRequestInteractionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"applicableApprovalRules\":[{\"allowMergeWhenInvalid\": true}]" + "," + "\"approved\":true" + ","
                    + "\"approvedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"canMerge\":true" + "," + "\"canUpdate\":true"
                    + "," + "\"duoCodeReviewLastLevel\":\"LITE\"" + "," + "\"reviewState\":\"UNREVIEWED\"" + ","
                    + "\"reviewed\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserMergeRequestInteractionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applicableApprovalRules(GitLabApprovalRuleSelector::allowMergeWhenInvalid));
        values.add(selector.approved());
        values.add(selector.approvedAt());
        values.add(selector.canMerge());
        values.add(selector.canUpdate());
        values.add(selector.duoCodeReviewLastLevel());
        values.add(selector.reviewState());
        values.add(selector.reviewed());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserMergeRequestInteractionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserMergeRequestInteractionSelectorImpl::new,
                GitLabUserMergeRequestInteractionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(true),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        true,
                        GitLabDuoCodeReviewLevel.LITE,
                        GitLabMergeRequestReviewState.UNREVIEWED,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
