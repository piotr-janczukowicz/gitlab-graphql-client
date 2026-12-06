package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeboxMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"weight\":1" + "}";

    private static List<Object> readWithArguments(final GitLabTimeboxMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.weight());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimeboxMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimeboxMetricsSelectorImpl::new,
                GitLabTimeboxMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
