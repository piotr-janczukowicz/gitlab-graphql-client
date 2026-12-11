package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceConnectedAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceProjectActivitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceUserActivitySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceMetricsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"agents\":{\"count\": 1}" + "," + "\"connectedAgents\":[{\"activeCount\": 1}]" + ","
                    + "\"sessionDistribution\":{\"totalDevelopers\": 1}" + "," + "\"sessions\":{\"count\": 1}" + ","
                    + "\"toolCalls\":{\"count\": 1}" + "," + "\"topProjects\":[{\"sessionCount\": 1}]" + ","
                    + "\"topUsers\":[{\"sessionCount\": 1}]" + "," + "\"violationsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agents(GitLabAiGovernanceKpiSelector::count));
        values.add(selector.connectedAgents(
                GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder.builder()
                        .limit(1)
                        .build(),
                GitLabAiGovernanceConnectedAgentSelector::activeCount));
        values.add(selector.sessionDistribution(GitLabAiGovernanceSessionDistributionSelector::totalDevelopers));
        values.add(selector.sessions(GitLabAiGovernanceKpiSelector::count));
        values.add(selector.toolCalls(GitLabAiGovernanceKpiSelector::count));
        values.add(selector.topProjects(
                GitLabAiGovernanceMetricsTopProjectsFilterBuilder.builder()
                        .limit(1)
                        .build(),
                GitLabAiGovernanceProjectActivitySelector::sessionCount));
        values.add(selector.topUsers(
                GitLabAiGovernanceMetricsTopUsersFilterBuilder.builder()
                        .limit(1)
                        .build(),
                GitLabAiGovernanceUserActivitySelector::sessionCount));
        values.add(selector.violationsCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiGovernanceMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.connectedAgents(GitLabAiGovernanceConnectedAgentSelector::activeCount));
        values.add(selector.topProjects(GitLabAiGovernanceProjectActivitySelector::sessionCount));
        values.add(selector.topUsers(GitLabAiGovernanceUserActivitySelector::sessionCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceMetricsSelectorImpl::new,
                GitLabAiGovernanceMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, List.of(1), 1, 1, 1, List.of(1), List.of(1), 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceMetricsSelectorImpl::new,
                GitLabAiGovernanceMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1), List.of(1), List.of(1));
    }
}
