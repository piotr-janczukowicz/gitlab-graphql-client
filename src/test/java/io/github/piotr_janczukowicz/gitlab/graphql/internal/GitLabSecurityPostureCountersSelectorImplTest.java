package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityPostureCountersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"total\":1" + "," + "\"withFailures\":1" + "," + "\"withScanners\":1"
            + "," + "\"withStale\":1" + "," + "\"withTriageCoverage\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityPostureCountersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.total());
        values.add(selector.withFailures());
        values.add(selector.withScanners());
        values.add(selector.withStale());
        values.add(selector.withTriageCoverage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityPostureCountersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityPostureCountersSelectorImpl::new,
                GitLabSecurityPostureCountersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1);
    }
}
