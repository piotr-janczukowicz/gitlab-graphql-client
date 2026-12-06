package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateVersionSelector;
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
class GitLabTerraformStateSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"deletedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"latestVersion\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"lockedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lockedByUser\":{\"active\": true}" + ","
                    + "\"name\":\"x\"" + "," + "\"permanentDeletionAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"protectionRuleExists\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"versions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitLabTerraformStateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.deletedAt());
        values.add(selector.id());
        values.add(selector.latestVersion(GitLabTerraformStateVersionSelector::createdAt));
        values.add(selector.lockedAt());
        values.add(selector.lockedByUser(GitLabUserCoreSelector::active));
        values.add(selector.name());
        values.add(selector.permanentDeletionAt());
        values.add(selector.protectionRuleExists());
        values.add(selector.updatedAt());
        values.add(selector.versions(Paging.first(1), GitLabTerraformStateVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformStateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformStateSelectorImpl::new,
                GitLabTerraformStateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
