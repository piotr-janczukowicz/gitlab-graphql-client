package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceSessionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentType\":\"x\"" + ","
            + "\"auditEvents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"auditEventsCount\":1" + "," + "\"downloadPath\":\"x\"" + "," + "\"flowType\":\"x\"" + ","
            + "\"id\":\"x\"" + ","
            + "\"mergeRequestLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"noteLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"sessionId\":\"x\"" + ","
            + "\"sessionStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"source\":\"GITLAB_DUO\"" + ","
            + "\"triggerEventType\":\"MENTION\"" + "," + "\"triggeredBy\":{\"active\": true}" + ","
            + "\"unresolvedViolationsCount\":1" + "," + "\"usage\":{\"credits\": 1.5}" + "," + "\"violationsCount\":1"
            + "," + "\"webPath\":\"x\"" + ","
            + "\"workItemLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceSessionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentType());
        values.add(selector.auditEvents(Paging.first(1), GitLabAiAuditEventSelector::createdAt));
        values.add(selector.auditEventsCount());
        values.add(selector.downloadPath());
        values.add(selector.flowType());
        values.add(selector.id());
        values.add(selector.mergeRequestLinks(
                Paging.first(1), GitLabAiGovernanceSessionMergeRequestLinkSelector::createdAt));
        values.add(selector.noteLinks(
                Paging.first(1),
                GitLabAiGovernanceSessionNoteLinksFilterBuilder.builder()
                        .excludeSessionEvents(true)
                        .build(),
                GitLabAiGovernanceSessionNoteLinkSelector::createdAt));
        values.add(selector.pipelineLinks(Paging.first(1), GitLabAiGovernanceSessionPipelineLinkSelector::createdAt));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sessionId());
        values.add(selector.sessionStartedAt());
        values.add(selector.source());
        values.add(selector.triggerEventType());
        values.add(selector.triggeredBy(GitLabUserCoreSelector::active));
        values.add(selector.unresolvedViolationsCount());
        values.add(selector.usage(GitLabAiGovernanceSessionUsageSelector::credits));
        values.add(selector.violationsCount());
        values.add(selector.webPath());
        values.add(selector.workItemLinks(Paging.first(1), GitLabAiGovernanceSessionWorkItemLinkSelector::createdAt));
        values.add(selector.workflowLinks(Paging.first(1), GitLabAiGovernanceSessionWorkflowLinkSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiGovernanceSessionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.noteLinks(Paging.first(1), GitLabAiGovernanceSessionNoteLinkSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceSessionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceSessionSelectorImpl::new,
                GitLabAiGovernanceSessionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1.5,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabAiGovernanceSessionSource.GITLAB_DUO,
                        GitLabAiGovernanceSessionTriggerEventType.MENTION,
                        true,
                        1,
                        1.5,
                        1,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceSessionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceSessionSelectorImpl::new,
                GitLabAiGovernanceSessionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
