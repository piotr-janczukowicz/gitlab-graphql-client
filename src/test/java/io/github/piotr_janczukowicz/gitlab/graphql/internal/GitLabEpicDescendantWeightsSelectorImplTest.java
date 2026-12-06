package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabEpicDescendantWeightsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"closedIssues\":1" + "," + "\"closedIssuesTotal\":\"1\"" + ","
            + "\"openedIssues\":1" + "," + "\"openedIssuesTotal\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabEpicDescendantWeightsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closedIssues());
        values.add(selector.closedIssuesTotal());
        values.add(selector.openedIssues());
        values.add(selector.openedIssuesTotal());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicDescendantWeightsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEpicDescendantWeightsSelectorImpl::new,
                GitLabEpicDescendantWeightsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, BigInteger.ONE, 1, BigInteger.ONE);
    }
}
