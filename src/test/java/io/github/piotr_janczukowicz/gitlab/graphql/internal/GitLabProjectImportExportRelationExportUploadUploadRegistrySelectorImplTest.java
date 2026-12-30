package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistryState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStateEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"checksumMismatch\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"dataManagementDetailsPath\":\"x\"" + "," + "\"forceToRedownload\":true" + "," + "\"id\":\"x\""
                    + "," + "\"lastSyncFailure\":\"x\"" + "," + "\"lastSyncedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"links\":[{\"path\": \"x\"}]" + "," + "\"missingOnPrimary\":true" + "," + "\"modelRecordId\":1"
                    + "," + "\"projectImportExportRelationExportUploadUploadId\":\"x\"" + ","
                    + "\"retryAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"retryCount\":1" + "," + "\"state\":\"PENDING\""
                    + "," + "\"verificationChecksum\":\"x\"" + "," + "\"verificationChecksumMismatched\":\"x\"" + ","
                    + "\"verificationFailure\":\"x\"" + "," + "\"verificationRetryAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"verificationRetryCount\":1" + "," + "\"verificationStartedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"verificationState\":\"PENDING\"" + "," + "\"verifiedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checksumMismatch());
        values.add(selector.createdAt());
        values.add(selector.dataManagementDetailsPath());
        values.add(selector.forceToRedownload());
        values.add(selector.id());
        values.add(selector.lastSyncFailure());
        values.add(selector.lastSyncedAt());
        values.add(selector.links(GitLabGeoRegistryLinkSelector::path));
        values.add(selector.missingOnPrimary());
        values.add(selector.modelRecordId());
        values.add(selector.projectImportExportRelationExportUploadUploadId());
        values.add(selector.retryAt());
        values.add(selector.retryCount());
        values.add(selector.state());
        values.add(selector.verificationChecksum());
        values.add(selector.verificationChecksumMismatched());
        values.add(selector.verificationFailure());
        values.add(selector.verificationRetryAt());
        values.add(selector.verificationRetryCount());
        values.add(selector.verificationStartedAt());
        values.add(selector.verificationState());
        values.add(selector.verifiedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl::new,
                        GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        true,
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        GitLabRegistryState.PENDING,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabVerificationStateEnum.PENDING,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
