package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionSnapshotSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDevopsAdoptionEnabledNamespaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"displayNamespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"id\":\"x\"" + "," + "\"latestSnapshot\":{\"codeOwnersUsedCount\": 1}" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"snapshots\":{\"nodes\": [{\"codeOwnersUsedCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabDevopsAdoptionEnabledNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.displayNamespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.latestSnapshot(GitLabDevopsAdoptionSnapshotSelector::codeOwnersUsedCount));
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.snapshots(
                Paging.first(1),
                GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder.builder()
                        .endTimeBefore(Instant.parse("2024-05-01T10:15:30Z"))
                        .endTimeAfter(Instant.parse("2024-05-01T10:15:30Z"))
                        .build(),
                GitLabDevopsAdoptionSnapshotSelector::codeOwnersUsedCount));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDevopsAdoptionEnabledNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.snapshots(Paging.first(1), GitLabDevopsAdoptionSnapshotSelector::codeOwnersUsedCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDevopsAdoptionEnabledNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDevopsAdoptionEnabledNamespaceSelectorImpl::new,
                GitLabDevopsAdoptionEnabledNamespaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, "x", new Connection<>(List.of(1), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDevopsAdoptionEnabledNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDevopsAdoptionEnabledNamespaceSelectorImpl::new,
                GitLabDevopsAdoptionEnabledNamespaceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }
}
