package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSuggestedReviewersTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accepted\":[\"x\"]" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"suggested\":[\"x\"]" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabSuggestedReviewersTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accepted());
        values.add(selector.createdAt());
        values.add(selector.suggested());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSuggestedReviewersTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSuggestedReviewersTypeSelectorImpl::new,
                GitLabSuggestedReviewersTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
