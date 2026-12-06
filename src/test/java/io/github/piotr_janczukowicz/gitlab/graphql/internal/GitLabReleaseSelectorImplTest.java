package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseEvidenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseLinksSelector;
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
class GitLabReleaseSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"assets\":{\"count\": 1}" + "," + "\"author\":{\"active\": true}"
            + "," + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
            + "\"evidences\":{\"nodes\": [{\"collectedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"historicalRelease\":true" + "," + "\"id\":\"x\"" + "," + "\"links\":{\"closedIssuesUrl\": \"x\"}"
            + ","
            + "\"milestones\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"releasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"tagName\":\"x\"" + ","
            + "\"tagPath\":\"x\"" + "," + "\"upcomingRelease\":true" + "}";

    private static List<Object> readWithArguments(final GitLabReleaseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assets(GitLabReleaseAssetsSelector::count));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.evidences(Paging.first(1), GitLabReleaseEvidenceSelector::collectedAt));
        values.add(selector.historicalRelease());
        values.add(selector.id());
        values.add(selector.links(GitLabReleaseLinksSelector::closedIssuesUrl));
        values.add(selector.milestones(Paging.first(1), GitLabMilestoneSelector::createdAt));
        values.add(selector.name());
        values.add(selector.releasedAt());
        values.add(selector.tagName());
        values.add(selector.tagPath());
        values.add(selector.upcomingRelease());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabReleaseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabReleaseSelectorImpl::new, GitLabReleaseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        true);
    }
}
