package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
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
class GitLabDesignSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"currentUserTodos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
            + "\"diffRefs\":{\"baseSha\": \"x\"}" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"event\":\"NONE\"" + "," + "\"filename\":\"x\"" + "," + "\"fullPath\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"image\":\"x\"" + "," + "\"imageV432x230\":\"x\"" + "," + "\"imported\":true"
            + "," + "\"importedFrom\":\"NONE\"" + "," + "\"issue\":{\"blocked\": true}" + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"notesCount\":1" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"versions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDesignSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.currentUserTodos(
                Paging.first(1),
                GitLabDesignCurrentUserTodosFilterBuilder.builder()
                        .state(GitLabTodoStateEnum.PENDING)
                        .noteId("x")
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.diffRefs(GitLabDiffRefsSelector::baseSha));
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.event());
        values.add(selector.filename());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.image());
        values.add(selector.imageV432x230());
        values.add(selector.imported());
        values.add(selector.importedFrom());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabDesignNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.notesCount());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.versions(
                Paging.first(1),
                GitLabDesignVersionsFilterBuilder.builder()
                        .earlierOrEqualToSha("x")
                        .earlierOrEqualToId("x")
                        .build(),
                GitLabDesignVersionSelector::createdAt));
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDesignSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentUserTodos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.versions(Paging.first(1), GitLabDesignVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDesignSelectorImpl::new, GitLabDesignSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabDesignVersionEvent.NONE,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        GitLabImportSource.NONE,
                        true,
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        1,
                        1.5,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDesignSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDesignSelectorImpl::new, GitLabDesignSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
