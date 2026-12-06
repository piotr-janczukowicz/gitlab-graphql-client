package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorFrequencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":1" + "," + "\"culprit\":\"x\"" + "," + "\"externalUrl\":\"x\"" + ","
                    + "\"firstSeen\":\"2024-05-01T10:15:30Z\"" + "," + "\"frequency\":[{\"count\": 1}]" + ","
                    + "\"id\":\"x\"" + "," + "\"lastSeen\":\"2024-05-01T10:15:30Z\"" + "," + "\"message\":\"x\"" + ","
                    + "\"sentryId\":\"x\"" + "," + "\"sentryProjectId\":\"x\"" + "," + "\"sentryProjectName\":\"x\""
                    + "," + "\"sentryProjectSlug\":\"x\"" + "," + "\"shortId\":\"x\"" + "," + "\"status\":\"RESOLVED\""
                    + "," + "\"title\":\"x\"" + "," + "\"type\":\"x\"" + "," + "\"userCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.culprit());
        values.add(selector.externalUrl());
        values.add(selector.firstSeen());
        values.add(selector.frequency(GitLabSentryErrorFrequencySelector::count));
        values.add(selector.id());
        values.add(selector.lastSeen());
        values.add(selector.message());
        values.add(selector.sentryId());
        values.add(selector.sentryProjectId());
        values.add(selector.sentryProjectName());
        values.add(selector.sentryProjectSlug());
        values.add(selector.shortId());
        values.add(selector.status());
        values.add(selector.title());
        values.add(selector.type());
        values.add(selector.userCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSentryErrorSelectorImpl::new, GitLabSentryErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of(1),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabSentryErrorStatus.RESOLVED,
                        "x",
                        "x",
                        1);
    }
}
