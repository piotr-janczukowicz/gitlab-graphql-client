package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRequirementControlCoverageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"failed\":1" + "," + "\"notApplicable\":1" + "," + "\"passed\":1" + "," + "\"pending\":1" + "}";

    private static List<Object> readWithArguments(final GitLabRequirementControlCoverageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.failed());
        values.add(selector.notApplicable());
        values.add(selector.passed());
        values.add(selector.pending());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRequirementControlCoverageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRequirementControlCoverageSelectorImpl::new,
                GitLabRequirementControlCoverageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1);
    }
}
