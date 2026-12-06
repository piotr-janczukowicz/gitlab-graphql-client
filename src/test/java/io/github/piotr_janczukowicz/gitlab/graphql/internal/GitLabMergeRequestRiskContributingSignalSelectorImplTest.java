package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskContributingSignalSelectorImplTest {

    private static final String RESPONSE = "{" + "\"contribution\":1.5" + "," + "\"detail\":\"x\"" + ","
            + "\"label\":\"x\"" + "," + "\"signal\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskContributingSignalSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contribution());
        values.add(selector.detail());
        values.add(selector.label());
        values.add(selector.signal());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestRiskContributingSignalSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestRiskContributingSignalSelectorImpl::new,
                GitLabMergeRequestRiskContributingSignalSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, "x", "x", "x");
    }
}
