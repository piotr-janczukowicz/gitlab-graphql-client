package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestPlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryManifestSelectorImplTest {

    private static final String RESPONSE = "{" + "\"architecture\":\"x\"" + "," + "\"artifactType\":\"x\"" + ","
            + "\"childrenCount\":1" + "," + "\"childrenPreview\":[{\"architecture\": \"x\"}]" + ","
            + "\"commitPath\":\"x\"" + "," + "\"commitSha\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"createdBy\":{\"active\": true}" + "," + "\"digest\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"job\":{\"active\": true}" + "," + "\"mediaType\":\"x\"" + "," + "\"os\":\"x\"" + ","
            + "\"osVariant\":\"x\"" + "," + "\"parentsPreview\":[\"x\"]" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"referrersCount\":1" + "," + "\"size\":\"1\""
            + "," + "\"subjectDigest\":\"x\"" + "," + "\"tagsCount\":1" + "," + "\"tagsPreview\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryManifestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architecture());
        values.add(selector.artifactType());
        values.add(selector.childrenCount());
        values.add(selector.childrenPreview(GitLabArtifactRegistryManifestPlatformSelector::architecture));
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
        values.add(selector.parentsPreview());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.referrersCount());
        values.add(selector.size());
        values.add(selector.subjectDigest());
        values.add(selector.tagsCount());
        values.add(selector.tagsPreview());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryManifestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryManifestSelectorImpl::new,
                GitLabArtifactRegistryManifestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        1,
                        List.of("x"),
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
                        1.5,
                        1,
                        BigInteger.ONE,
                        "x",
                        1,
                        List.of("x"));
    }
}
