package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdArtifactSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdVersionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactSource\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"digest\":\"x\"" + ","
            + "\"environments\":{\"nodes\": [{\"applicationsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"reference\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"verified\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCdVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactSource(GitLabCdArtifactSourceSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.digest());
        values.add(selector.environments(Paging.first(1), GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.reference());
        values.add(selector.updatedAt());
        values.add(selector.verified());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdVersionSelectorImpl::new, GitLabCdVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(1), false, null),
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
