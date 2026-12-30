package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralAssignableUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSettingsDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryAssociationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionDetailsSelector;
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
class GitLabArtifactCentralRepositoryDetailsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactFilters\":[\"NAME\"]" + "," + "\"artifactsCount\":\"1\""
            + ","
            + "\"assignableUsers\":{\"nodes\": [{\"inheritedRole\": \"ARTIFACT_VIEWER\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"currentUserAccess\":{\"canReadInheritedRoles\": true}" + ","
            + "\"debianSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + "," + "\"description\":\"x\"" + ","
            + "\"downloadsCount\":\"1\"" + "," + "\"format\":\"DOCKER\"" + "," + "\"id\":\"x\"" + ","
            + "\"image\":{\"id\": \"x\"}" + ","
            + "\"images\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"kind\":\"HOSTED\"" + "," + "\"lastUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"manifest\":{\"architecture\": \"x\"}" + "," + "\"name\":\"x\"" + ","
            + "\"package\":{\"__typename\": \"ArtifactCentralDebianPackageDetails\", \"id\": \"x\"}" + ","
            + "\"packages\":{\"nodes\": [{\"__typename\": \"ArtifactCentralDebianPackage\", \"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"rpmSettings\":{\"secondarySigningKeyFingerprint\": \"x\"}" + ","
            + "\"settings\":{\"cacheValidityHours\": 1}" + "," + "\"sizeBytes\":\"1\"" + ","
            + "\"statistics\":{\"imagesCount\": \"1\"}" + "," + "\"updatedBy\":{\"active\": true}" + ","
            + "\"upstreamRepositories\":[{\"id\": \"x\"}]" + "," + "\"userPermissions\":{\"createArtifact\": true}"
            + "," + "\"version\":{\"architecture\": \"x\"}" + "," + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactFilters());
        values.add(selector.artifactsCount());
        values.add(selector.assignableUsers(
                "x", Paging.first(1), GitLabArtifactCentralAssignableUserSelector::inheritedRole));
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.currentUserAccess(GitLabArtifactCentralCurrentUserAccessSelector::canReadInheritedRoles));
        values.add(
                selector.debianSettings(GitLabArtifactCentralDebianSettingsSelector::secondarySigningKeyFingerprint));
        values.add(selector.description());
        values.add(selector.downloadsCount());
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.image("x", GitLabArtifactCentralImageSelector::id));
        values.add(selector.images(
                Paging.first(1),
                GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder.builder()
                        .search("x")
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .lastDownloadedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitLabArtifactCentralImageSelector::id));
        values.add(selector.kind());
        values.add(selector.lastUpdatedAt());
        values.add(selector.manifest("x", "x", GitLabArtifactCentralManifestDetailsSelector::architecture));
        values.add(selector.name());
        values.add(selector.packageValue(
                "x",
                child -> child.on(
                        GitLabArtifactCentralDebianPackageDetailsSelector.class,
                        GitLabArtifactCentralDebianPackageDetailsSelector::id)));
        values.add(selector.packages(
                Paging.first(1),
                GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder.builder()
                        .search("x")
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .lastDownloadedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sizeMin(BigInteger.ONE)
                        .sizeMax(BigInteger.ONE)
                        .build(),
                child -> child.on(
                        GitLabArtifactCentralDebianPackageSelector.class,
                        GitLabArtifactCentralDebianPackageSelector::id)));
        values.add(
                selector.rpmSettings(GitLabArtifactCentralRpmSettingsDetailsSelector::secondarySigningKeyFingerprint));
        values.add(selector.settings(GitLabArtifactCentralRemoteSettingsSelector::cacheValidityHours));
        values.add(selector.sizeBytes());
        values.add(selector.statistics(GitLabArtifactCentralRepositoryStatisticsSelector::imagesCount));
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.upstreamRepositories(GitLabArtifactCentralUpstreamRepositoryAssociationSelector::id));
        values.add(selector.userPermissions(GitLabArtifactCentralRepositoryPermissionsSelector::createArtifact));
        values.add(selector.version("x", "x", GitLabArtifactCentralVersionDetailsSelector::architecture));
        values.add(selector.visibility());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactCentralRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.images(Paging.first(1), GitLabArtifactCentralImageSelector::id));
        values.add(selector.packages(
                Paging.first(1),
                child -> child.on(
                        GitLabArtifactCentralDebianPackageSelector.class,
                        GitLabArtifactCentralDebianPackageSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRepositoryDetailsSelectorImpl::new,
                GitLabArtifactCentralRepositoryDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabArtifactCentralArtifactFilter.NAME),
                        BigInteger.ONE,
                        new Connection<>(List.of(GitLabArtifactCentralRole.ARTIFACT_VIEWER), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        "x",
                        "x",
                        BigInteger.ONE,
                        GitLabArtifactCentralRepositoryFormat.DOCKER,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        GitLabArtifactCentralRepositoryKind.HOSTED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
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
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRepositoryDetailsSelectorImpl::new,
                GitLabArtifactCentralRepositoryDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null), new Connection<>(List.of("x"), false, null));
    }
}
