package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDecisionLogSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"decisions\":{\"nodes\": [{\"archivedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDecisionLogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.decisions(
                Paging.first(1),
                GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder.builder()
                        .states(List.of(GitLabWorkItemDecisionState.ACTIVE))
                        .build(),
                GitLabWorkItemDecisionSelector::archivedAt));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetDecisionLogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.decisions(Paging.first(1), GitLabWorkItemDecisionSelector::archivedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDecisionLogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDecisionLogSelectorImpl::new,
                GitLabWorkItemWidgetDecisionLogSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDecisionLogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDecisionLogSelectorImpl::new,
                GitLabWorkItemWidgetDecisionLogSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
