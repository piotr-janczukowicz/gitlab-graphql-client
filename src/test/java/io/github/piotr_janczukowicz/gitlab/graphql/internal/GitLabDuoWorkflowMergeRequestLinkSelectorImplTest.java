package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowMergeRequestLinkSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"linkType\":\"SOURCE\"" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"workflow\":{\"agentName\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowMergeRequestLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.linkType());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.workflow(GitLabDuoWorkflowSelector::agentName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowMergeRequestLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowMergeRequestLinkSelectorImpl::new,
                GitLabDuoWorkflowMergeRequestLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), GitLabDuoWorkflowMergeRequestLinkType.SOURCE, true, "x");
    }
}
