package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabChatUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"completeDuoChatResponseEventCount\":1" + ","
            + "\"lastDuoActivityOn\":\"2024-05-01\"" + "," + "\"reportDuoChatTokenUsageEventCount\":1" + ","
            + "\"requestDuoChatResponseEventCount\":1" + "," + "\"toolFailedDuoChatEventCount\":1" + ","
            + "\"toolSucceededDuoChatEventCount\":1" + "," + "\"totalEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabChatUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completeDuoChatResponseEventCount());
        values.add(selector.lastDuoActivityOn());
        values.add(selector.reportDuoChatTokenUsageEventCount());
        values.add(selector.requestDuoChatResponseEventCount());
        values.add(selector.toolFailedDuoChatEventCount());
        values.add(selector.toolSucceededDuoChatEventCount());
        values.add(selector.totalEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabChatUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabChatUserMetricsSelectorImpl::new,
                GitLabChatUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, LocalDate.of(2024, 5, 1), 1, 1, 1, 1, 1);
    }
}
