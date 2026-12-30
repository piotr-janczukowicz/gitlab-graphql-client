package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardPage;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitNamespaceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"access\":{\"reason\": \"FREE_PLAN\"}" + "," + "\"discoveryCard\":{\"show\": true}" + ","
                    + "\"enabled\":true" + "," + "\"enabledAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"indexing\":{\"lastCompletedAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"indexingStatus\":{\"phase\": \"NOT_STARTED\"}" + ","
                    + "\"itemCounts\":{\"areas\": [{\"name\": \"x\"}]}" + ","
                    + "\"trial\":{\"expiresOn\": \"2024-05-01\"}" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.access(GitLabOrbitAccessSelector::reason));
        values.add(selector.discoveryCard(
                GitLabOrbitDiscoveryCardPage.PROJECT_OVERVIEW, GitLabOrbitDiscoveryCardSelector::show));
        values.add(selector.enabled());
        values.add(selector.enabledAt());
        values.add(selector.indexing(GitLabOrbitIndexingSelector::lastCompletedAt));
        values.add(selector.indexingStatus(GitLabOrbitIndexingStatusSelector::phase));
        values.add(selector.itemCounts(child -> child.areas(GitLabOrbitItemCountAreaSelector::name)));
        values.add(selector.trial(GitLabOrbitTrialSelector::expiresOn));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitNamespaceSelectorImpl::new,
                GitLabOrbitNamespaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabOrbitAccessReason.FREE_PLAN,
                        true,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabOrbitIndexingPhase.NOT_STARTED,
                        List.of("x"),
                        LocalDate.of(2024, 5, 1));
    }
}
