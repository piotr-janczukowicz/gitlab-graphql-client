package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanQuestionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanReadinessScoreStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSoftwareFactorySelector;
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
class GitLabWorkItemWidgetAgentPlanSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiPlanningEnabled\":true" + "," + "\"content\":\"x\"" + ","
            + "\"contentHtml\":\"x\"" + "," + "\"generationStatus\":\"NOT_STARTED\"" + "," + "\"hasContent\":true" + ","
            + "\"latestWorkflowId\":\"x\"" + "," + "\"openQuestionsCount\":1" + ","
            + "\"questions\":{\"nodes\": [{\"answered\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"readinessScore\":1" + "," + "\"readinessScoreFeedback\":\"x\"" + ","
            + "\"readinessScoreFeedbackHtml\":\"x\"" + "," + "\"readinessScoreStatus\":\"EVALUATED\"" + ","
            + "\"softwareFactory\":{\"canSend\": true}" + "," + "\"type\":\"AGENT_PLAN\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetAgentPlanSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiPlanningEnabled());
        values.add(selector.content());
        values.add(selector.contentHtml());
        values.add(selector.generationStatus());
        values.add(selector.hasContent());
        values.add(selector.latestWorkflowId());
        values.add(selector.openQuestionsCount());
        values.add(selector.questions(Paging.first(1), GitLabWorkItemAgentPlanQuestionSelector::answered));
        values.add(selector.readinessScore());
        values.add(selector.readinessScoreFeedback());
        values.add(selector.readinessScoreFeedbackHtml());
        values.add(selector.readinessScoreStatus());
        values.add(selector.softwareFactory(GitLabWorkItemSoftwareFactorySelector::canSend));
        values.add(selector.type());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetAgentPlanSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetAgentPlanSelectorImpl::new,
                GitLabWorkItemWidgetAgentPlanSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        GitLabWorkItemAgentPlanGenerationStatus.NOT_STARTED,
                        true,
                        "x",
                        1,
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        "x",
                        GitLabWorkItemAgentPlanReadinessScoreStatus.EVALUATED,
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
