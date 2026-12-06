package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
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
class GitLabDuoWorkflowSessionArtifactSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentType\":\"x\"" + ","
            + "\"auditEvents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"auditEventsCount\":1" + "," + "\"creditsUsed\":1.5" + "," + "\"downloadPath\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"triggeredBy\":{\"active\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"workflowCreatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"workflowDefinition\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowSessionArtifactSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentType());
        values.add(selector.auditEvents(Paging.first(1), GitLabAiAuditEventSelector::createdAt));
        values.add(selector.auditEventsCount());
        values.add(selector.creditsUsed());
        values.add(selector.downloadPath());
        values.add(selector.id());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.triggeredBy(GitLabUserCoreSelector::active));
        values.add(selector.webPath());
        values.add(selector.workflowCreatedAt());
        values.add(selector.workflowDefinition());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowSessionArtifactSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowSessionArtifactSelectorImpl::new,
                GitLabDuoWorkflowSessionArtifactSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        1,
                        1.5,
                        "x",
                        "x",
                        1.5,
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
