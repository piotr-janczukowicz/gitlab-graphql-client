package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestExternalIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestLinkedWorkItemSelectorImplTest {

    private static final String RESPONSE = "{" + "\"externalIssue\":{\"reference\": \"x\"}" + ","
            + "\"linkType\":\"CLOSES\"" + "," + "\"workItem\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestLinkedWorkItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalIssue(GitLabMergeRequestExternalIssueSelector::reference));
        values.add(selector.linkType());
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestLinkedWorkItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestLinkedWorkItemSelectorImpl::new,
                GitLabMergeRequestLinkedWorkItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabMergeRequestWorkItemLinkType.CLOSES, true);
    }
}
