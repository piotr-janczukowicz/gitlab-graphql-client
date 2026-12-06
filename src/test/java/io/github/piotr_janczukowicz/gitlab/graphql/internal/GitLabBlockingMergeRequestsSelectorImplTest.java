package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBlockingMergeRequestsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"hiddenCount\":1" + "," + "\"totalCount\":1" + ","
            + "\"visibleMergeRequests\":[{\"allowCollaboration\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabBlockingMergeRequestsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hiddenCount());
        values.add(selector.totalCount());
        values.add(selector.visibleMergeRequests(GitLabMergeRequestSelector::allowCollaboration));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBlockingMergeRequestsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBlockingMergeRequestsSelectorImpl::new,
                GitLabBlockingMergeRequestsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, List.of(true));
    }
}
