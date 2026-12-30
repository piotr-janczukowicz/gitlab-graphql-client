package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanEstimateState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanEstimateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"effort\":\"x\"" + "," + "\"label\":\"x\"" + "," + "\"max\":1" + ","
            + "\"min\":1" + "," + "\"model\":\"x\"" + "," + "\"state\":\"RANGE\"" + "," + "\"typical\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityScanEstimateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.effort());
        values.add(selector.label());
        values.add(selector.max());
        values.add(selector.min());
        values.add(selector.model());
        values.add(selector.state());
        values.add(selector.typical());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityScanEstimateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityScanEstimateSelectorImpl::new,
                GitLabSecurityScanEstimateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, 1, "x", GitLabSecurityScanEstimateState.RANGE, 1);
    }
}
