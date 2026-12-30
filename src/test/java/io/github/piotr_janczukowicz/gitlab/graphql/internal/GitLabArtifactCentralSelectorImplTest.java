package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNamespaceStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeySelector;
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
class GitLabArtifactCentralSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"debianSigningKey\":{\"algorithm\": \"RSA3072\"}" + ","
            + "\"debianSigningKeys\":{\"nodes\": [{\"algorithm\": \"RSA3072\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"rpmSigningKey\":{\"algorithm\": \"RSA3072\"}" + ","
            + "\"rpmSigningKeys\":{\"nodes\": [{\"algorithm\": \"RSA3072\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"slug\":\"x\"" + "," + "\"statistics\":{\"deduplicatedSizeBytes\": \"1\"}" + ","
            + "\"status\":\"x\"" + "," + "\"suspensionDate\":\"2024-05-01\"" + ","
            + "\"userPermissions\":{\"createRepository\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.debianSigningKey("x", GitLabArtifactCentralDebianSigningKeySelector::algorithm));
        values.add(
                selector.debianSigningKeys(Paging.first(1), GitLabArtifactCentralDebianSigningKeySelector::algorithm));
        values.add(selector.id());
        values.add(selector.rpmSigningKey("x", GitLabArtifactCentralRpmSigningKeySelector::algorithm));
        values.add(selector.rpmSigningKeys(Paging.first(1), GitLabArtifactCentralRpmSigningKeySelector::algorithm));
        values.add(selector.slug());
        values.add(selector.statistics(GitLabArtifactCentralNamespaceStatisticsSelector::deduplicatedSizeBytes));
        values.add(selector.status());
        values.add(selector.suspensionDate());
        values.add(selector.userPermissions(GitLabArtifactCentralNamespacePermissionsSelector::createRepository));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralSelectorImpl::new,
                GitLabArtifactCentralSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabArtifactCentralDebianSigningKeyAlgorithm.RSA3072,
                        new Connection<>(List.of(GitLabArtifactCentralDebianSigningKeyAlgorithm.RSA3072), false, null),
                        "x",
                        GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072,
                        new Connection<>(List.of(GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072), false, null),
                        "x",
                        BigInteger.ONE,
                        "x",
                        LocalDate.of(2024, 5, 1),
                        true);
    }
}
