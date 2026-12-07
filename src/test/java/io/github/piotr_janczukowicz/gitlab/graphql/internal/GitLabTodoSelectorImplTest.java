package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabTodoSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"assigned\"" + "," + "\"author\":{\"active\": true}" + ","
            + "\"body\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"memberAccessType\":\"x\""
            + "," + "\"note\":{\"agentSessionAction\": \"STARTED\"}" + "," + "\"pipeline\":{\"active\": true}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"reviewId\":\"x\"" + ","
            + "\"snoozedUntil\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"pending\"" + ","
            + "\"target\":{\"name\": \"x\"}" + "," + "\"targetEntity\":{\"name\": \"x\"}" + ","
            + "\"targetType\":\"COMMIT\"" + "," + "\"targetUrl\":\"x\"" + "," + "\"transferFailedRetryUrl\":\"x\"" + ","
            + "\"transferFailureReason\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTodoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.body());
        values.add(selector.createdAt());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.memberAccessType());
        values.add(selector.note(GitLabNoteSelector::agentSessionAction));
        values.add(selector.pipeline(GitLabPipelineSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.reviewId());
        values.add(selector.snoozedUntil());
        values.add(selector.state());
        values.add(selector.target(GitLabTodoableSelector::name));
        values.add(selector.targetEntity(GitLabTodoableSelector::name));
        values.add(selector.targetType());
        values.add(selector.targetUrl());
        values.add(selector.transferFailedRetryUrl());
        values.add(selector.transferFailureReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTodoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTodoSelectorImpl::new, GitLabTodoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabTodoActionEnum.ASSIGNED,
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        true,
                        1.5,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabTodoStateEnum.PENDING,
                        "x",
                        "x",
                        GitLabTodoTargetEnum.COMMIT,
                        "x",
                        "x",
                        "x");
    }
}
