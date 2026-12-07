package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRepositorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactsCount\":\"1\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"description\":\"x\"" + "," + "\"downloadsCount\":\"1\"" + "," + "\"format\":\"DOCKER\"" + ","
            + "\"id\":\"x\"" + "," + "\"kind\":\"HOSTED\"" + "," + "\"lastUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"name\":\"x\"" + "," + "\"rpmSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + ","
            + "\"settings\":{\"cacheValidityHours\": 1}" + "," + "\"sizeBytes\":\"1\"" + ","
            + "\"updatedBy\":{\"active\": true}" + "," + "\"userPermissions\":{\"createArtifact\": true}" + ","
            + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactsCount());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.description());
        values.add(selector.downloadsCount());
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.lastUpdatedAt());
        values.add(selector.name());
        values.add(selector.rpmSettings(GitLabArtifactRegistryRpmSettingsSelector::secondarySigningKeyFingerprint));
        values.add(selector.settings(GitLabArtifactRegistryRemoteSettingsSelector::cacheValidityHours));
        values.add(selector.sizeBytes());
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabArtifactRegistryRepositoryPermissionsSelector::createArtifact));
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRepositorySelectorImpl::new,
                GitLabArtifactRegistryRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        BigInteger.ONE,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        BigInteger.ONE,
                        GitLabArtifactRegistryRepositoryFormat.DOCKER,
                        "x",
                        GitLabArtifactRegistryRepositoryKind.HOSTED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        1,
                        BigInteger.ONE,
                        true,
                        true,
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE);
    }
}
