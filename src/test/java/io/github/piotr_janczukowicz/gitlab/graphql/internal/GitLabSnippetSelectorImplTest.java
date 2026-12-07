package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + ","
            + "\"blobs\":{\"nodes\": [{\"binary\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fileName\":\"x\"" + "," + "\"hidden\":true" + "," + "\"httpUrlToRepo\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"imported\":true" + "," + "\"importedFrom\":\"NONE\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"rawUrl\":\"x\"" + ","
            + "\"sshUrlToRepo\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"titleHtml\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"userPermissions\":{\"adminSnippet\": true}" + ","
            + "\"visibilityLevel\":\"private\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSnippetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.blobs(
                Paging.first(1),
                GitLabSnippetBlobsFilterBuilder.builder().paths(List.of("x")).build(),
                GitLabSnippetBlobSelector::binary));
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.fileName());
        values.add(selector.hidden());
        values.add(selector.httpUrlToRepo());
        values.add(selector.id());
        values.add(selector.imported());
        values.add(selector.importedFrom());
        values.add(selector.notes(
                Paging.first(1),
                GitLabSnippetNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.rawUrl());
        values.add(selector.sshUrlToRepo());
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabSnippetPermissionsSelector::adminSnippet));
        values.add(selector.visibilityLevel());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSnippetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blobs(Paging.first(1), GitLabSnippetBlobSelector::binary));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSnippetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSnippetSelectorImpl::new, GitLabSnippetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        true,
                        "x",
                        "x",
                        true,
                        GitLabImportSource.NONE,
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        1.5,
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabVisibilityLevelsEnum.PRIVATE,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSnippetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSnippetSelectorImpl::new, GitLabSnippetSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null));
    }
}
