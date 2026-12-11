package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSuggestionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSystemNoteMetadataSelector;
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
class GitLabNoteSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentPresence\":{\"agentCatalogWebPath\": \"x\"}" + ","
            + "\"agentSessionAction\":\"STARTED\"" + "," + "\"agentSessionFailureReason\":\"x\"" + ","
            + "\"author\":{\"active\": true}" + "," + "\"authorIsContributor\":true" + ","
            + "\"awardEmoji\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"body\":\"x\"" + "," + "\"bodyFirstLineHtml\":\"x\"" + "," + "\"bodyHtml\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"discussion\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"duoCreatedSession\":{\"agentName\": \"x\"}" + "," + "\"duoTriggeredSession\":{\"agentName\": \"x\"}"
            + ","
            + "\"duoWorkflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"externalAuthor\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"imported\":true" + ","
            + "\"internal\":true" + "," + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"lastEditedBy\":{\"active\": true}" + "," + "\"maxAccessLevelOfAuthor\":\"x\"" + ","
            + "\"noteableId\":1" + "," + "\"noteableType\":\"x\"" + "," + "\"position\":{\"filePath\": \"x\"}" + ","
            + "\"postingUser\":{\"active\": true}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"resolvable\":true" + "," + "\"resolved\":true" + "," + "\"resolvedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"resolvedBy\":{\"active\": true}" + "," + "\"reviewId\":\"x\"" + ","
            + "\"suggestions\":{\"nodes\": [{\"applied\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"system\":true" + "," + "\"systemNoteIconName\":\"x\"" + ","
            + "\"systemNoteMetadata\":{\"action\": \"x\"}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"url\":\"x\"" + "," + "\"userPermissions\":{\"adminNote\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabNoteSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPresence(GitLabDuoWorkflowAgentPresenceSelector::agentCatalogWebPath));
        values.add(selector.agentSessionAction());
        values.add(selector.agentSessionFailureReason());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.authorIsContributor());
        values.add(selector.awardEmoji(Paging.first(1), GitLabAwardEmojiSelector::description));
        values.add(selector.body());
        values.add(selector.bodyFirstLineHtml());
        values.add(selector.bodyHtml());
        values.add(selector.createdAt());
        values.add(selector.discussion(GitLabDiscussionSelector::createdAt));
        values.add(selector.duoCreatedSession(GitLabDuoWorkflowSelector::agentName));
        values.add(selector.duoTriggeredSession(GitLabDuoWorkflowSelector::agentName));
        values.add(selector.duoWorkflowLinks(
                Paging.first(1),
                GitLabNoteDuoWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowNoteLinkType.CREATED)
                        .build(),
                GitLabDuoWorkflowNoteLinkSelector::createdAt));
        values.add(selector.externalAuthor());
        values.add(selector.id());
        values.add(selector.imported());
        values.add(selector.internal());
        values.add(selector.lastEditedAt());
        values.add(selector.lastEditedBy(GitLabUserCoreSelector::active));
        values.add(selector.maxAccessLevelOfAuthor());
        values.add(selector.noteableId());
        values.add(selector.noteableType());
        values.add(selector.position(GitLabDiffPositionSelector::filePath));
        values.add(selector.postingUser(GitLabUserCoreSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.resolvable());
        values.add(selector.resolved());
        values.add(selector.resolvedAt());
        values.add(selector.resolvedBy(GitLabUserCoreSelector::active));
        values.add(selector.reviewId());
        values.add(selector.suggestions(Paging.first(1), GitLabSuggestionSelector::applied));
        values.add(selector.system());
        values.add(selector.systemNoteIconName());
        values.add(selector.systemNoteMetadata(GitLabSystemNoteMetadataSelector::action));
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userPermissions(GitLabNotePermissionsSelector::adminNote));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabNoteSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duoWorkflowLinks(Paging.first(1), GitLabDuoWorkflowNoteLinkSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNoteSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabNoteSelectorImpl::new, GitLabNoteSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        "x",
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        1,
                        "x",
                        "x",
                        true,
                        1.5,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabNoteSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabNoteSelectorImpl::new, GitLabNoteSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
