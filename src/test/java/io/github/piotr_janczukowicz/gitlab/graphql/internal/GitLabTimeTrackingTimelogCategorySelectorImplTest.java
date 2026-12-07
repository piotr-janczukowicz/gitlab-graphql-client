package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeTrackingTimelogCategorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"billable\":true" + "," + "\"billingRate\":1.5" + ","
            + "\"color\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabTimeTrackingTimelogCategorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.billable());
        values.add(selector.billingRate());
        values.add(selector.color());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimeTrackingTimelogCategorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimeTrackingTimelogCategorySelectorImpl::new,
                GitLabTimeTrackingTimelogCategorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1.5,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
