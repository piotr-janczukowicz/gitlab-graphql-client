package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiDurationStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"mean\":1.5" + "," + "\"p50\":1.5" + "," + "\"p75\":1.5" + ","
            + "\"p90\":1.5" + "," + "\"p95\":1.5" + "," + "\"p99\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabCiDurationStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.mean());
        values.add(selector.p50());
        values.add(selector.p75());
        values.add(selector.p90());
        values.add(selector.p95());
        values.add(selector.p99());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiDurationStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiDurationStatisticsSelectorImpl::new,
                GitLabCiDurationStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, 1.5, 1.5, 1.5, 1.5);
    }
}
