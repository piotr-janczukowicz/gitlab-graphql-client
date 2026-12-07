package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNamespaceStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"rpmSigningKeys\":{\"nodes\": [{\"algorithm\": \"RSA3072\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"slug\":\"x\"" + "," + "\"statistics\":{\"deduplicatedSizeBytes\": \"1\"}" + ","
            + "\"status\":\"x\"" + "," + "\"suspensionDate\":\"2024-05-01\"" + ","
            + "\"userPermissions\":{\"createRepository\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.rpmSigningKeys(Paging.first(1), GitLabArtifactRegistryRpmSigningKeySelector::algorithm));
        values.add(selector.slug());
        values.add(selector.statistics(GitLabArtifactRegistryNamespaceStatisticsSelector::deduplicatedSizeBytes));
        values.add(selector.status());
        values.add(selector.suspensionDate());
        values.add(selector.userPermissions(GitLabArtifactRegistryNamespacePermissionsSelector::createRepository));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistrySelectorImpl::new,
                GitLabArtifactRegistrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        new Connection<>(List.of(GitLabArtifactRegistryRpmSigningKeyAlgorithm.RSA3072), false, null),
                        "x",
                        BigInteger.ONE,
                        "x",
                        LocalDate.of(2024, 5, 1),
                        true);
    }
}
