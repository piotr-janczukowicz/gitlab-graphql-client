package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallRotationActivePeriodTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"endTime\":\"x\"" + "," + "\"startTime\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOncallRotationActivePeriodTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.endTime());
        values.add(selector.startTime());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOncallRotationActivePeriodTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOncallRotationActivePeriodTypeSelectorImpl::new,
                GitLabOncallRotationActivePeriodTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
