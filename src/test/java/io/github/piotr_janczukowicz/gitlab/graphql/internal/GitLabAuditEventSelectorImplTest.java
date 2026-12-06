package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"details\":\"x\"" + "," + "\"entityId\":\"x\"" + ","
            + "\"entityPath\":\"x\"" + "," + "\"entityType\":\"x\"" + "," + "\"eventName\":\"x\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"ipAddress\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"targetDetails\":\"x\"" + ","
            + "\"targetId\":\"x\"" + "," + "\"targetType\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabAuditEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.details());
        values.add(selector.entityId());
        values.add(selector.entityPath());
        values.add(selector.entityType());
        values.add(selector.eventName());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.ipAddress());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.targetDetails());
        values.add(selector.targetId());
        values.add(selector.targetType());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAuditEventSelectorImpl::new, GitLabAuditEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        1.5,
                        "x",
                        "x",
                        "x",
                        true);
    }
}
