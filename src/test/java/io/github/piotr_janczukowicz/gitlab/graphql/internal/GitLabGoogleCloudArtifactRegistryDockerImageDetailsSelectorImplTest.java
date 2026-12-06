package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactRegistryImageUrl\":\"x\"" + ","
            + "\"buildTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"digest\":\"x\"" + "," + "\"image\":\"x\"" + ","
            + "\"imageSizeBytes\":\"x\"" + "," + "\"location\":\"x\"" + "," + "\"mediaType\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"projectId\":\"x\"" + "," + "\"repository\":\"x\"" + "," + "\"tags\":[\"x\"]"
            + "," + "\"updateTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"uploadTime\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"uri\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactRegistryImageUrl());
        values.add(selector.buildTime());
        values.add(selector.digest());
        values.add(selector.image());
        values.add(selector.imageSizeBytes());
        values.add(selector.location());
        values.add(selector.mediaType());
        values.add(selector.name());
        values.add(selector.projectId());
        values.add(selector.repository());
        values.add(selector.tags());
        values.add(selector.updateTime());
        values.add(selector.uploadTime());
        values.add(selector.uri());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
