package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationScanStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"potentialSecrets\":{\"nodes\": [{\"reasons\": [{\"kind\": \"SECRET_DETECTION_RULE\"}]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"scanStatus\":\"SCANNING\"" + "," + "\"scannedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiVariablesSecretsMigrationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.potentialSecrets(
                Paging.first(1), child -> child.reasons(GitLabCiVariablePotentialSecretReasonSelector::kind)));
        values.add(selector.scanStatus());
        values.add(selector.scannedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(
                                List.of(List.of(GitLabCiVariablePotentialSecretReasonKind.SECRET_DETECTION_RULE)),
                                false,
                                null),
                        GitLabCiVariablesSecretsMigrationScanStatus.SCANNING,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
