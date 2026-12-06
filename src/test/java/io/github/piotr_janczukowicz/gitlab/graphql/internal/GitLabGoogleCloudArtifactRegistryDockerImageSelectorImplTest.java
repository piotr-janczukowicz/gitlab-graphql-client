package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudArtifactRegistryDockerImageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"digest\":\"x\"" + "," + "\"image\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"tags\":[\"x\"]" + "," + "\"updateTime\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"uploadTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"uri\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudArtifactRegistryDockerImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.digest());
        values.add(selector.image());
        values.add(selector.name());
        values.add(selector.tags());
        values.add(selector.updateTime());
        values.add(selector.uploadTime());
        values.add(selector.uri());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryDockerImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryDockerImageSelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryDockerImageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
