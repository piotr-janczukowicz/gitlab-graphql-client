package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionStatisticsSelector;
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
class GitLabArtifactRegistryVersionDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commitPath\":\"x\"" + "," + "\"commitSha\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"distTags\":[\"x\"]" + ","
            + "\"files\":{\"nodes\": [{\"__typename\": \"ArtifactRegistryMavenVersionFile\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"sizeBytes\":\"1\"" + "," + "\"statistics\":{\"filesCount\": \"1\"}" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryVersionDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitPath());
        values.add(selector.commitSha());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.distTags());
        values.add(selector.files(
                Paging.first(1),
                child -> child.on(
                        GitLabArtifactRegistryMavenVersionFileSelector.class,
                        GitLabArtifactRegistryMavenVersionFileSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sizeBytes());
        values.add(selector.statistics(GitLabArtifactRegistryVersionStatisticsSelector::filesCount));
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryVersionDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryVersionDetailsSelectorImpl::new,
                GitLabArtifactRegistryVersionDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x",
                        1.5,
                        BigInteger.ONE,
                        BigInteger.ONE,
                        "x");
    }
}
