package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiUserMemorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"content\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiUserMemorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.createdAt());
        values.add(selector.updatedAt());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiUserMemorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiUserMemorySelectorImpl::new, GitLabAiUserMemorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", Instant.parse("2024-05-01T10:15:30Z"), Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
