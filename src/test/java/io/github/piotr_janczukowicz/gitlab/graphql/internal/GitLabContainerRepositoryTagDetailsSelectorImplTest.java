package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImageManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImagePlatformSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRepositoryTagDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"digest\":\"x\""
            + "," + "\"location\":\"x\"" + "," + "\"manifests\":[{\"digest\": \"x\"}]" + "," + "\"mediaType\":\"x\""
            + "," + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"platform\":{\"architecture\": \"x\"}" + ","
            + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"totalSize\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryTagDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.digest());
        values.add(selector.location());
        values.add(selector.manifests(GitLabContainerRepositoryImageManifestSelector::digest));
        values.add(selector.mediaType());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.platform(GitLabContainerRepositoryImagePlatformSelector::architecture));
        values.add(selector.publishedAt());
        values.add(selector.totalSize());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryTagDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryTagDetailsSelectorImpl::new,
                GitLabContainerRepositoryTagDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        BigInteger.ONE);
    }
}
