package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiProjectMemorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"content\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"id\":\"x\"" + "," + "\"summary\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiProjectMemorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.summary());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiProjectMemorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiProjectMemorySelectorImpl::new,
                GitLabAiProjectMemorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), "x", "x");
    }
}
