package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRepositorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactFilters\":[\"NAME\"]" + "," + "\"artifactsCount\":\"1\""
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"debianSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + "," + "\"description\":\"x\"" + ","
            + "\"downloadsCount\":\"1\"" + "," + "\"format\":\"DOCKER\"" + "," + "\"id\":\"x\"" + ","
            + "\"kind\":\"HOSTED\"" + "," + "\"lastUpdatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"name\":\"x\"" + ","
            + "\"rpmSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + ","
            + "\"settings\":{\"cacheValidityHours\": 1}" + "," + "\"sizeBytes\":\"1\"" + ","
            + "\"updatedBy\":{\"active\": true}" + "," + "\"userPermissions\":{\"createArtifact\": true}" + ","
            + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactFilters());
        values.add(selector.artifactsCount());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(
                selector.debianSettings(GitLabArtifactCentralDebianSettingsSelector::secondarySigningKeyFingerprint));
        values.add(selector.description());
        values.add(selector.downloadsCount());
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.lastUpdatedAt());
        values.add(selector.name());
        values.add(selector.rpmSettings(GitLabArtifactCentralRpmSettingsSelector::secondarySigningKeyFingerprint));
        values.add(selector.settings(GitLabArtifactCentralRemoteSettingsSelector::cacheValidityHours));
        values.add(selector.sizeBytes());
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabArtifactCentralRepositoryPermissionsSelector::createArtifact));
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRepositorySelectorImpl::new,
                GitLabArtifactCentralRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabArtifactCentralArtifactFilter.NAME),
                        BigInteger.ONE,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        BigInteger.ONE,
                        GitLabArtifactCentralRepositoryFormat.DOCKER,
                        "x",
                        GitLabArtifactCentralRepositoryKind.HOSTED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        1,
                        BigInteger.ONE,
                        true,
                        true,
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE);
    }
}
