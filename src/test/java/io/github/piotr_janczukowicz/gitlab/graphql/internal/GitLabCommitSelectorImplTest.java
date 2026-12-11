package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitLatestPipelineFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScopeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCommitSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"agentSessions\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"active\": true}" + "," + "\"authorEmail\":\"x\"" + "," + "\"authorGravatar\":\"x\""
            + "," + "\"authorName\":\"x\"" + "," + "\"authoredDate\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"committedDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"committerEmail\":\"x\"" + ","
            + "\"committerName\":\"x\"" + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
            + "\"diffStats\":[{\"additions\": 1}]" + "," + "\"diffStatsSummary\":{\"additions\": 1}" + ","
            + "\"diffs\":[{\"aMode\": \"x\"}]" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullTitle\":\"x\"" + "," + "\"fullTitleHtml\":\"x\"" + "," + "\"hasAgentSession\":true" + ","
            + "\"id\":\"x\"" + "," + "\"latestPipeline\":{\"active\": true}" + "," + "\"message\":\"x\"" + ","
            + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"parentSha\":\"x\"" + ","
            + "\"pipelines\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"sha\":\"x\"" + "," + "\"shortId\":\"x\"" + "," + "\"signature\":{\"commitSha\": \"x\"}" + ","
            + "\"signatureHtml\":\"x\"" + "," + "\"tags\":[\"x\"]" + "," + "\"title\":\"x\"" + ","
            + "\"titleHtml\":\"x\"" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCommitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentSessions(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.authorEmail());
        values.add(selector.authorGravatar());
        values.add(selector.authorName());
        values.add(selector.authoredDate());
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.committedDate());
        values.add(selector.committerEmail());
        values.add(selector.committerName());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.diffStats(GitLabDiffStatsSelector::additions));
        values.add(selector.diffStatsSummary(GitLabDiffStatsSummarySelector::additions));
        values.add(selector.diffs(GitLabDiffSelector::aMode));
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.fullTitle());
        values.add(selector.fullTitleHtml());
        values.add(selector.hasAgentSession());
        values.add(selector.id());
        values.add(selector.latestPipeline(
                GitLabCommitLatestPipelineFilterBuilder.builder().ref("x").build(), GitLabPipelineSelector::active));
        values.add(selector.message());
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabCommitNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.parentSha());
        values.add(selector.pipelines(
                Paging.first(1),
                GitLabCommitPipelinesFilterBuilder.builder()
                        .status(GitLabPipelineStatusEnum.CREATED)
                        .scope(GitLabPipelineScopeEnum.RUNNING)
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .sha("x")
                        .source("x")
                        .ids(List.of("x"))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .username("x")
                        .build(),
                GitLabPipelineSelector::active));
        values.add(selector.sha());
        values.add(selector.shortId());
        values.add(selector.signature(GitLabCommitSignatureSelector::commitSha));
        values.add(selector.signatureHtml());
        values.add(selector.tags());
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCommitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.latestPipeline(GitLabPipelineSelector::active));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.pipelines(Paging.first(1), GitLabPipelineSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCommitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCommitSelectorImpl::new, GitLabCommitSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        "x",
                        "x",
                        OffsetDateTime.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        OffsetDateTime.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of(1),
                        1,
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        "x",
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCommitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCommitSelectorImpl::new, GitLabCommitSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
