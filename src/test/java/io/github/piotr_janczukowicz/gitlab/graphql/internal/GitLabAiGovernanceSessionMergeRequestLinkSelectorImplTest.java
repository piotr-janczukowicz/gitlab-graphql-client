package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceSessionMergeRequestLinkSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"linkType\":\"SOURCE\"" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiGovernanceSessionMergeRequestLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.linkType());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceSessionMergeRequestLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceSessionMergeRequestLinkSelectorImpl::new,
                GitLabAiGovernanceSessionMergeRequestLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), "x", GitLabDuoWorkflowMergeRequestLinkType.SOURCE, true);
    }
}
