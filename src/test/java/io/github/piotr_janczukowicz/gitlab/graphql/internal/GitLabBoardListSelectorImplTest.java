package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabListLimitMetric;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardListSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"assignee\":{\"active\": true}" + "," + "\"collapsed\":true" + "," + "\"id\":\"x\"" + ","
                    + "\"issues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"issuesCount\":1" + "," + "\"iteration\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"label\":{\"archived\": true}" + "," + "\"limitMetric\":\"all_metrics\"" + ","
                    + "\"listType\":\"x\"" + "," + "\"maxIssueCount\":1" + "," + "\"maxIssueWeight\":1" + ","
                    + "\"milestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"position\":1" + ","
                    + "\"status\":{\"category\": \"TRIAGE\"}" + "," + "\"title\":\"x\"" + ","
                    + "\"totalIssueWeight\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabBoardListSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignee(GitLabUserCoreSelector::active));
        values.add(selector.collapsed());
        values.add(selector.id());
        values.add(selector.issues(
                Paging.first(1),
                GitLabBoardListIssuesFilterBuilder.builder()
                        .filters(GitLabBoardIssueInputBuilder.builder().build())
                        .build(),
                GitLabIssueSelector::blocked));
        values.add(selector.issuesCount());
        values.add(selector.iteration(GitLabIterationSelector::createdAt));
        values.add(selector.label(GitLabLabelSelector::archived));
        values.add(selector.limitMetric());
        values.add(selector.listType());
        values.add(selector.maxIssueCount());
        values.add(selector.maxIssueWeight());
        values.add(selector.milestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.position());
        values.add(selector.status(GitLabWorkItemStatusSelector::category));
        values.add(selector.title());
        values.add(selector.totalIssueWeight());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabBoardListSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issues(Paging.first(1), GitLabIssueSelector::blocked));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBoardListSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardListSelectorImpl::new, GitLabBoardListSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabListLimitMetric.ALL_METRICS,
                        "x",
                        1,
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        "x",
                        BigInteger.ONE);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabBoardListSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardListSelectorImpl::new, GitLabBoardListSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
