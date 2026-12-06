package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomDashboardInterfaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"config\":\"text\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"slug\":\"x\""
            + "," + "\"system\":true" + "," + "\"__typename\":\"CustomDashboard\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomDashboardInterfaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.config());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.slug());
        values.add(selector.system());
        values.add(selector.on(GitLabCustomDashboardSelector.class, GitLabCustomDashboardSelector::config));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomDashboardInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomDashboardInterfaceSelectorImpl::new,
                GitLabCustomDashboardInterfaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        GitLabJson.of("text"));
    }
}
