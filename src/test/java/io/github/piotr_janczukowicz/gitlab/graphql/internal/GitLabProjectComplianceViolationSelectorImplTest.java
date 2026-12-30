package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationNotesFilterBuilder;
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
class GitLabProjectComplianceViolationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"aiAuditEvent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"aiAuditEventId\":\"x\"" + "," + "\"aiGovernanceSession\":{\"agentType\": \"x\"}" + ","
            + "\"auditEvent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"complianceControl\":{\"controlType\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + ","
            + "\"issues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"status\":\"DETECTED\"" + ","
            + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectComplianceViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiAuditEvent(GitLabAiAuditEventSelector::createdAt));
        values.add(selector.aiAuditEventId());
        values.add(selector.aiGovernanceSession(GitLabAiGovernanceSessionSelector::agentType));
        values.add(selector.auditEvent(GitLabAuditEventSelector::createdAt));
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.complianceControl(GitLabComplianceRequirementsControlSelector::controlType));
        values.add(selector.createdAt());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.id());
        values.add(selector.issues(Paging.first(1), GitLabIssueSelector::blocked));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabProjectComplianceViolationNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.status());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabProjectComplianceViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectComplianceViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectComplianceViolationSelectorImpl::new,
                GitLabProjectComplianceViolationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        1.5,
                        GitLabComplianceViolationStatus.DETECTED,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabProjectComplianceViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectComplianceViolationSelectorImpl::new,
                GitLabProjectComplianceViolationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null));
    }
}
