package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetRolloutsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus;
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
class GitLabCdVersionSetSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"application\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"author\":{\"active\": true}"
                    + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
                    + "\"entriesDigest\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
                    + "\"rollouts\":{\"nodes\": [{\"awaitingApproval\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"status\":\"DEPLOYING\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"versionSetEntries\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitLabCdVersionSetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.application(GitLabCdApplicationSelector::createdAt));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.entriesDigest());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.rollouts(
                Paging.first(1),
                GitLabCdVersionSetRolloutsFilterBuilder.builder()
                        .statuses(List.of(GitLabCdRolloutStatus.ACTIVE))
                        .search("x")
                        .build(),
                GitLabCdRolloutSelector::awaitingApproval));
        values.add(selector.status());
        values.add(selector.updatedAt());
        values.add(selector.versionSetEntries(Paging.first(1), GitLabCdVersionSetEntrySelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCdVersionSetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.rollouts(Paging.first(1), GitLabCdRolloutSelector::awaitingApproval));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdVersionSetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdVersionSetSelectorImpl::new, GitLabCdVersionSetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        GitLabCdVersionSetStatus.DEPLOYING,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCdVersionSetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdVersionSetSelectorImpl::new,
                GitLabCdVersionSetSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
