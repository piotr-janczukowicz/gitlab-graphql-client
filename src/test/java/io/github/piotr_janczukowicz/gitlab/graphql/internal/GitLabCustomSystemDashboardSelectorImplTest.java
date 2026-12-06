package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomSystemDashboardSelectorImplTest {

    private static final String RESPONSE = "{" + "\"config\":\"text\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"errors\":[\"x\"]" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"slug\":\"x\"" + "," + "\"system\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCustomSystemDashboardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.config());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.errors());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.slug());
        values.add(selector.system());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomSystemDashboardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomSystemDashboardSelectorImpl::new,
                GitLabCustomSystemDashboardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        true);
    }
}
