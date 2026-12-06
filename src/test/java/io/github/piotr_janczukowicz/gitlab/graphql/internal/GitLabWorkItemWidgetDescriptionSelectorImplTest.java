package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDescriptionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + "," + "\"edited\":true" + ","
                    + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lastEditedBy\":{\"active\": true}" + ","
                    + "\"taskCompletionStatus\":{\"completedCount\": 1}" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDescriptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.edited());
        values.add(selector.lastEditedAt());
        values.add(selector.lastEditedBy(GitLabUserCoreSelector::active));
        values.add(selector.taskCompletionStatus(GitLabTaskCompletionStatusSelector::completedCount));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDescriptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDescriptionSelectorImpl::new,
                GitLabWorkItemWidgetDescriptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        1,
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
