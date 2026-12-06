package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabActiveTrialSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"endDate\":\"2024-05-01\"" + "," + "\"startDate\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitLabActiveTrialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.endDate());
        values.add(selector.startDate());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabActiveTrialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabActiveTrialSelectorImpl::new, GitLabActiveTrialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), LocalDate.of(2024, 5, 1));
    }
}
