package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFindingCustomRiskScoresSetErrorSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"code\":\"x\"" + "," + "\"findingUuid\":\"x\"" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabFindingCustomRiskScoresSetErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.code());
        values.add(selector.findingUuid());
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabFindingCustomRiskScoresSetErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabFindingCustomRiskScoresSetErrorSelectorImpl::new,
                GitLabFindingCustomRiskScoresSetErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
