package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiAuditEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"complianceViolations\":[{\"aiAuditEventId\": \"x\"}]" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"details\":\"text\"" + ","
                    + "\"eventName\":\"x\"" + "," + "\"humanAuthor\":{\"active\": true}" + "," + "\"id\":\"x\"" + ","
                    + "\"ipAddress\":\"x\"" + "," + "\"sessionId\":\"x\"" + "," + "\"workflowId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiAuditEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.complianceViolations(GitLabProjectComplianceViolationSelector::aiAuditEventId));
        values.add(selector.createdAt());
        values.add(selector.details());
        values.add(selector.eventName());
        values.add(selector.humanAuthor(GitLabUserCoreSelector::active));
        values.add(selector.id());
        values.add(selector.ipAddress());
        values.add(selector.sessionId());
        values.add(selector.workflowId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiAuditEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiAuditEventSelectorImpl::new, GitLabAiAuditEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabJson.of("text"),
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
