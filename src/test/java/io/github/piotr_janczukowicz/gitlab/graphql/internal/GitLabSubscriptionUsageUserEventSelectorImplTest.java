package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSubscriptionUsageUserEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"billable\":true" + "," + "\"creditsUsed\":1.5" + ","
            + "\"eventType\":\"x\"" + "," + "\"flowType\":\"x\"" + ","
            + "\"location\":{\"__typename\": \"Group\", \"achievementsPath\": \"x\"}" + "," + "\"locationId\":\"x\""
            + "," + "\"sessionLink\":\"x\"" + "," + "\"skipReason\":\"x\"" + ","
            + "\"timestamp\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageUserEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.billable());
        values.add(selector.creditsUsed());
        values.add(selector.eventType());
        values.add(selector.flowType());
        values.add(
                selector.location(child -> child.on(GitLabGroupSelector.class, GitLabGroupSelector::achievementsPath)));
        values.add(selector.locationId());
        values.add(selector.sessionLink());
        values.add(selector.skipReason());
        values.add(selector.timestamp());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUserEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUserEventSelectorImpl::new,
                GitLabSubscriptionUsageUserEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, 1.5, "x", "x", "x", "x", "x", "x", Instant.parse("2024-05-01T10:15:30Z"));
    }
}
