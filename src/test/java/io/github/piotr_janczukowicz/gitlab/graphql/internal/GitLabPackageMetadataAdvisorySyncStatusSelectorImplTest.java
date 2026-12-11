package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageMetadataAdvisorySyncStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"purlTypes\":[{\"lastSyncedAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"syncedRecently\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPackageMetadataAdvisorySyncStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.purlTypes(
                GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder.builder()
                        .status(List.of(GitLabPackageMetadataAdvisorySyncState.DISABLED))
                        .build(),
                GitLabPackageMetadataAdvisorySyncSelector::lastSyncedAt));
        values.add(selector.syncedRecently());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabPackageMetadataAdvisorySyncStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.purlTypes(GitLabPackageMetadataAdvisorySyncSelector::lastSyncedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataAdvisorySyncStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataAdvisorySyncStatusSelectorImpl::new,
                GitLabPackageMetadataAdvisorySyncStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(Instant.parse("2024-05-01T10:15:30Z")), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataAdvisorySyncStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataAdvisorySyncStatusSelectorImpl::new,
                GitLabPackageMetadataAdvisorySyncStatusSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(Instant.parse("2024-05-01T10:15:30Z")));
    }
}
