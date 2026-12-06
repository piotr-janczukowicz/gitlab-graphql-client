package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabReleaseLinksSelectorImplTest {

    private static final String RESPONSE = "{" + "\"closedIssuesUrl\":\"x\"" + "," + "\"closedMergeRequestsUrl\":\"x\""
            + "," + "\"editUrl\":\"x\"" + "," + "\"mergedMergeRequestsUrl\":\"x\"" + "," + "\"openedIssuesUrl\":\"x\""
            + "," + "\"openedMergeRequestsUrl\":\"x\"" + "," + "\"selfUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabReleaseLinksSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closedIssuesUrl());
        values.add(selector.closedMergeRequestsUrl());
        values.add(selector.editUrl());
        values.add(selector.mergedMergeRequestsUrl());
        values.add(selector.openedIssuesUrl());
        values.add(selector.openedMergeRequestsUrl());
        values.add(selector.selfUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabReleaseLinksSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabReleaseLinksSelectorImpl::new, GitLabReleaseLinksSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x");
    }
}
