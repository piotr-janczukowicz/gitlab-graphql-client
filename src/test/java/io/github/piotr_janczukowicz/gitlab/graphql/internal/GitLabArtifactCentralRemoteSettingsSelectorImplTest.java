package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRemoteSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cacheValidityHours\":1" + "," + "\"credentialsCleared\":true" + ","
            + "\"hasCredentials\":true" + "," + "\"lastHealthCheckedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"lastHealthStatus\":\"UNKNOWN\"" + "," + "\"metadataCacheValidityHours\":1" + ","
            + "\"snapshotMetadataAlwaysRevalidate\":true" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralRemoteSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheValidityHours());
        values.add(selector.credentialsCleared());
        values.add(selector.hasCredentials());
        values.add(selector.lastHealthCheckedAt());
        values.add(selector.lastHealthStatus());
        values.add(selector.metadataCacheValidityHours());
        values.add(selector.snapshotMetadataAlwaysRevalidate());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRemoteSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRemoteSettingsSelectorImpl::new,
                GitLabArtifactCentralRemoteSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        true,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabArtifactCentralHealthStatus.UNKNOWN,
                        1,
                        true,
                        "x");
    }
}
