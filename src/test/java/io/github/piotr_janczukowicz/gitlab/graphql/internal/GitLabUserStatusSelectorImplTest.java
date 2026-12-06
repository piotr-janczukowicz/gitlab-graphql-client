package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"availability\":\"NOT_SET\"" + "," + "\"clearStatusAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"disabledForDuoUsage\":true" + "," + "\"disabledForDuoUsageReason\":\"x\"" + ","
                    + "\"emoji\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"messageHtml\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availability());
        values.add(selector.clearStatusAt());
        values.add(selector.disabledForDuoUsage());
        values.add(selector.disabledForDuoUsageReason());
        values.add(selector.emoji());
        values.add(selector.message());
        values.add(selector.messageHtml());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabUserStatusSelectorImpl::new, GitLabUserStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAvailabilityEnum.NOT_SET,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
