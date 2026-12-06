package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributionKind;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskContributionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"contribution\":1.5" + "," + "\"description\":\"x\"" + ","
            + "\"evidence\":\"x\"" + "," + "\"identifier\":\"x\"" + "," + "\"kind\":\"SIGNAL\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contribution());
        values.add(selector.description());
        values.add(selector.evidence());
        values.add(selector.identifier());
        values.add(selector.kind());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestRiskContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestRiskContributionSelectorImpl::new,
                GitLabMergeRequestRiskContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, "x", "x", "x", GitLabMergeRequestRiskContributionKind.SIGNAL);
    }
}
