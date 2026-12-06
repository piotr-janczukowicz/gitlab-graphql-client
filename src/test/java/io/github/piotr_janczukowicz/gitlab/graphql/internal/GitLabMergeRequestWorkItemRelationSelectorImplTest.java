package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestWorkItemRelationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"fromMrDescription\":true" + "," + "\"id\":\"x\"" + ","
            + "\"linkType\":\"CLOSES\"" + "," + "\"workItem\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestWorkItemRelationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fromMrDescription());
        values.add(selector.id());
        values.add(selector.linkType());
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestWorkItemRelationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestWorkItemRelationSelectorImpl::new,
                GitLabMergeRequestWorkItemRelationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", GitLabMergeRequestWorkItemLinkType.CLOSES, true);
    }
}
