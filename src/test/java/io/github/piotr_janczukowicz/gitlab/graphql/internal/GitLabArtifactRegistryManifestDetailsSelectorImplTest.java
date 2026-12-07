package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestAnnotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestPlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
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
class GitLabArtifactRegistryManifestDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"annotations\":[{\"key\": \"x\"}]" + "," + "\"architecture\":\"x\""
            + "," + "\"artifactType\":\"x\"" + "," + "\"children\":[{\"architecture\": \"x\"}]" + ","
            + "\"childrenCount\":1" + "," + "\"commitPath\":\"x\"" + "," + "\"commitSha\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"digest\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"job\":{\"active\": true}" + ","
            + "\"mediaType\":\"x\"" + "," + "\"os\":\"x\"" + "," + "\"osVariant\":\"x\"" + ","
            + "\"parentDigests\":[\"x\"]" + "," + "\"parentsCount\":1" + "," + "\"payload\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"referrers\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"referrersCount\":1" + "," + "\"size\":\"1\"" + "," + "\"subjectDigest\":\"x\"" + ","
            + "\"tags\":[\"x\"]" + "," + "\"tagsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryManifestDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.annotations(GitLabArtifactRegistryManifestAnnotationSelector::key));
        values.add(selector.architecture());
        values.add(selector.artifactType());
        values.add(selector.children(GitLabArtifactRegistryManifestPlatformSelector::architecture));
        values.add(selector.childrenCount());
        values.add(selector.commitPath());
        values.add(selector.commitSha());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.digest());
        values.add(selector.id());
        values.add(selector.job(GitLabCiJobSelector::active));
        values.add(selector.mediaType());
        values.add(selector.os());
        values.add(selector.osVariant());
        values.add(selector.parentDigests());
        values.add(selector.parentsCount());
        values.add(selector.payload());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.referrers(Paging.first(1), GitLabArtifactRegistryManifestSelector::architecture));
        values.add(selector.referrersCount());
        values.add(selector.size());
        values.add(selector.subjectDigest());
        values.add(selector.tags());
        values.add(selector.tagsCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryManifestDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryManifestDetailsSelectorImpl::new,
                GitLabArtifactRegistryManifestDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        "x",
                        "x",
                        List.of("x"),
                        1,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        1,
                        "x",
                        1.5,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        BigInteger.ONE,
                        "x",
                        List.of("x"),
                        1);
    }
}
