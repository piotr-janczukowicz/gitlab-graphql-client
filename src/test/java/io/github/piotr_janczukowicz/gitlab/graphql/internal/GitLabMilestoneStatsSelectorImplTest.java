package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMilestoneStatsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"closedIssuesCount\":1" + "," + "\"totalIssuesCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabMilestoneStatsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closedIssuesCount());
        values.add(selector.totalIssuesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMilestoneStatsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMilestoneStatsSelectorImpl::new,
                GitLabMilestoneStatsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
