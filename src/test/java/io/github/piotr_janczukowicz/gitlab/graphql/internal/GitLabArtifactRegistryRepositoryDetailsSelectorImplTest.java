package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryAssignableUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryGoPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryGoPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositoryAssociationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRepositoryDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactsCount\":\"1\"" + ","
            + "\"assignableUsers\":{\"nodes\": [{\"inheritedRole\": \"ARTIFACT_VIEWER\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"currentUserAccess\":{\"canReadInheritedRoles\": true}" + "," + "\"description\":\"x\"" + ","
            + "\"downloadsCount\":\"1\"" + "," + "\"format\":\"DOCKER\"" + "," + "\"id\":\"x\"" + ","
            + "\"image\":{\"id\": \"x\"}" + ","
            + "\"images\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"kind\":\"HOSTED\"" + "," + "\"lastUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"manifest\":{\"architecture\": \"x\"}" + "," + "\"name\":\"x\"" + ","
            + "\"package\":{\"__typename\": \"ArtifactRegistryGoPackageDetails\", \"id\": \"x\"}" + ","
            + "\"packages\":{\"nodes\": [{\"__typename\": \"ArtifactRegistryGoPackage\", \"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"rpmSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + ","
            + "\"settings\":{\"cacheValidityHours\": 1}" + "," + "\"sizeBytes\":\"1\"" + ","
            + "\"statistics\":{\"imagesCount\": \"1\"}" + "," + "\"updatedBy\":{\"active\": true}" + ","
            + "\"upstreamRepositories\":[{\"id\": \"x\"}]" + "," + "\"userPermissions\":{\"createArtifact\": true}"
            + "," + "\"version\":{\"architecture\": \"x\"}" + "," + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactsCount());
        values.add(selector.assignableUsers(
                "x", Paging.first(1), GitLabArtifactRegistryAssignableUserSelector::inheritedRole));
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.currentUserAccess(GitLabArtifactRegistryCurrentUserAccessSelector::canReadInheritedRoles));
        values.add(selector.description());
        values.add(selector.downloadsCount());
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.image("x", GitLabArtifactRegistryImageSelector::id));
        values.add(selector.images(Paging.first(1), GitLabArtifactRegistryImageSelector::id));
        values.add(selector.kind());
        values.add(selector.lastUpdatedAt());
        values.add(selector.manifest("x", "x", GitLabArtifactRegistryManifestDetailsSelector::architecture));
        values.add(selector.name());
        values.add(selector.packageValue(
                "x",
                child -> child.on(
                        GitLabArtifactRegistryGoPackageDetailsSelector.class,
                        GitLabArtifactRegistryGoPackageDetailsSelector::id)));
        values.add(selector.packages(
                Paging.first(1),
                GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder.builder()
                        .search("x")
                        .build(),
                child -> child.on(
                        GitLabArtifactRegistryGoPackageSelector.class, GitLabArtifactRegistryGoPackageSelector::id)));
        values.add(selector.rpmSettings(GitLabArtifactRegistryRpmSettingsSelector::secondarySigningKeyFingerprint));
        values.add(selector.settings(GitLabArtifactRegistryRemoteSettingsSelector::cacheValidityHours));
        values.add(selector.sizeBytes());
        values.add(selector.statistics(GitLabArtifactRegistryRepositoryStatisticsSelector::imagesCount));
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.upstreamRepositories(GitLabArtifactRegistryUpstreamRepositoryAssociationSelector::id));
        values.add(selector.userPermissions(GitLabArtifactRegistryRepositoryPermissionsSelector::createArtifact));
        values.add(selector.version("x", "x", GitLabArtifactRegistryVersionDetailsSelector::architecture));
        values.add(selector.visibility());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.packages(
                Paging.first(1),
                child -> child.on(
                        GitLabArtifactRegistryGoPackageSelector.class, GitLabArtifactRegistryGoPackageSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRepositoryDetailsSelectorImpl::new,
                GitLabArtifactRegistryRepositoryDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        BigInteger.ONE,
                        new Connection<>(List.of(GitLabArtifactRegistryRole.ARTIFACT_VIEWER), false, null),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        true,
                        "x",
                        BigInteger.ONE,
                        GitLabArtifactRegistryRepositoryFormat.DOCKER,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        GitLabArtifactRegistryRepositoryKind.HOSTED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1,
                        BigInteger.ONE,
                        BigInteger.ONE,
                        true,
                        List.of("x"),
                        true,
                        "x",
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRepositoryDetailsSelectorImpl::new,
                GitLabArtifactRegistryRepositoryDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
