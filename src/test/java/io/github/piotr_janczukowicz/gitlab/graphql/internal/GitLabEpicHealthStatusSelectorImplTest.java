package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicHealthStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"issuesAtRisk\":1" + "," + "\"issuesNeedingAttention\":1" + "," + "\"issuesOnTrack\":1" + "}";

    private static List<Object> readWithArguments(final GitLabEpicHealthStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issuesAtRisk());
        values.add(selector.issuesNeedingAttention());
        values.add(selector.issuesOnTrack());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicHealthStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEpicHealthStatusSelectorImpl::new,
                GitLabEpicHealthStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}
