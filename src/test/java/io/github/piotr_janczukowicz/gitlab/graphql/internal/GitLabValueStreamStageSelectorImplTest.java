package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamStageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"custom\":true" + "," + "\"endEventHtmlDescription\":\"x\"" + ","
            + "\"endEventIdentifier\":\"ISSUE_CREATED\"" + "," + "\"endEventLabel\":{\"archived\": true}" + ","
            + "\"hidden\":true" + "," + "\"id\":\"x\"" + "," + "\"metrics\":{\"average\": {\"identifier\": \"x\"}}"
            + "," + "\"name\":\"x\"" + "," + "\"startEventHtmlDescription\":\"x\"" + ","
            + "\"startEventIdentifier\":\"ISSUE_CREATED\"" + "," + "\"startEventLabel\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.custom());
        values.add(selector.endEventHtmlDescription());
        values.add(selector.endEventIdentifier());
        values.add(selector.endEventLabel(GitLabLabelSelector::archived));
        values.add(selector.hidden());
        values.add(selector.id());
        values.add(selector.metrics(
                GitLabTimeframeBuilder.builder()
                        .start(LocalDate.of(2024, 5, 1))
                        .end(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabValueStreamStageMetricsFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                                .build())
                        .projectIds(List.of("x"))
                        .build(),
                child -> child.average(GitLabValueStreamAnalyticsMetricSelector::identifier)));
        values.add(selector.name());
        values.add(selector.startEventHtmlDescription());
        values.add(selector.startEventIdentifier());
        values.add(selector.startEventLabel(GitLabLabelSelector::archived));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabValueStreamStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(
                GitLabTimeframeBuilder.builder()
                        .start(LocalDate.of(2024, 5, 1))
                        .end(LocalDate.of(2024, 5, 1))
                        .build(),
                child -> child.average(GitLabValueStreamAnalyticsMetricSelector::identifier)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageSelectorImpl::new,
                GitLabValueStreamStageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        GitLabValueStreamStageEvent.ISSUE_CREATED,
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabValueStreamStageEvent.ISSUE_CREATED,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageSelectorImpl::new,
                GitLabValueStreamStageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
