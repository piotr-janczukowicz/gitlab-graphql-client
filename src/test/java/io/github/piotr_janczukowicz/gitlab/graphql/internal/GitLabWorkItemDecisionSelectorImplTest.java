package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemDecisionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"archivedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"author\":{\"active\": true}" + ","
                    + "\"description\":\"x\"" + "," + "\"descriptionVersion\":{\"description\": \"x\"}" + ","
                    + "\"discussionId\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"noteUrl\":\"x\"" + ","
                    + "\"options\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"question\":\"x\"" + "," + "\"resolutionRationale\":\"x\"" + ","
                    + "\"resolvedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"resolvedBy\":{\"active\": true}" + ","
                    + "\"resolvingNoteId\":\"x\"" + "," + "\"sourceLink\":\"x\"" + "," + "\"state\":\"ACTIVE\"" + ","
                    + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemDecisionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archivedAt());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.description());
        values.add(selector.descriptionVersion(GitLabDescriptionVersionSelector::description));
        values.add(selector.discussionId());
        values.add(selector.id());
        values.add(selector.noteUrl());
        values.add(selector.options(Paging.first(1), GitLabWorkItemDecisionOptionSelector::content));
        values.add(selector.question());
        values.add(selector.resolutionRationale());
        values.add(selector.resolvedAt());
        values.add(selector.resolvedBy(GitLabUserCoreSelector::active));
        values.add(selector.resolvingNoteId());
        values.add(selector.sourceLink());
        values.add(selector.state());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemDecisionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemDecisionSelectorImpl::new,
                GitLabWorkItemDecisionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        GitLabWorkItemDecisionState.ACTIVE,
                        "x");
    }
}
