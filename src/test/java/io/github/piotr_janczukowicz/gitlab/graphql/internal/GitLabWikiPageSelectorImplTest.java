package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPagePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageVersionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"awardEmoji\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"content\":\"x\"" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"lastVersion\":{\"authorName\": \"x\"}" + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"slug\":\"x\"" + "," + "\"subscribed\":true" + "," + "\"title\":\"x\"" + ","
            + "\"userNotesCount\":1" + "," + "\"userPermissions\":{\"awardEmoji\": true}" + ","
            + "\"versions\":{\"nodes\": [{\"authorName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabWikiPageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.awardEmoji(Paging.first(1), GitLabAwardEmojiSelector::description));
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.content());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.id());
        values.add(selector.lastVersion(GitLabWikiPageVersionSelector::authorName));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabWikiPageNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.slug());
        values.add(selector.subscribed());
        values.add(selector.title());
        values.add(selector.userNotesCount());
        values.add(selector.userPermissions(GitLabWikiPagePermissionsSelector::awardEmoji));
        values.add(selector.versions(Paging.first(1), GitLabWikiPageVersionSelector::authorName));
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWikiPageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWikiPageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWikiPageSelectorImpl::new, GitLabWikiPageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x",
                        true,
                        "x",
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWikiPageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWikiPageSelectorImpl::new, GitLabWikiPageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null));
    }
}
