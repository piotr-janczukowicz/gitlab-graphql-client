package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionStatisticsSelector;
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
class GitLabArtifactRegistryVersionDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"architecture\":\"x\"" + "," + "\"commitPath\":\"x\"" + ","
            + "\"commitSha\":\"x\"" + "," + "\"component\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdBy\":{\"active\": true}" + "," + "\"distTags\":[\"x\"]" + "," + "\"epoch\":1" + ","
            + "\"fileName\":\"x\"" + ","
            + "\"files\":{\"nodes\": [{\"__typename\": \"ArtifactRegistryMavenVersionFile\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"job\":{\"active\": true}" + "," + "\"modH1\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"release\":\"x\"" + "," + "\"sha256\":\"x\""
            + "," + "\"sizeBytes\":\"1\"" + "," + "\"statistics\":{\"filesCount\": \"1\"}" + "," + "\"suite\":\"x\""
            + "," + "\"summary\":\"x\"" + "," + "\"version\":\"x\"" + "," + "\"zipH1\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryVersionDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architecture());
        values.add(selector.commitPath());
        values.add(selector.commitSha());
        values.add(selector.component());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.distTags());
        values.add(selector.epoch());
        values.add(selector.fileName());
        values.add(selector.files(
                Paging.first(1),
                child -> child.on(
                        GitLabArtifactRegistryMavenVersionFileSelector.class,
                        GitLabArtifactRegistryMavenVersionFileSelector::createdAt)));
        values.add(selector.id());
        values.add(selector.job(GitLabCiJobSelector::active));
        values.add(selector.modH1());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.release());
        values.add(selector.sha256());
        values.add(selector.sizeBytes());
        values.add(selector.statistics(GitLabArtifactRegistryVersionStatisticsSelector::filesCount));
        values.add(selector.suite());
        values.add(selector.summary());
        values.add(selector.version());
        values.add(selector.zipH1());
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
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        List.of("x"),
                        1,
                        "x",
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x",
                        true,
                        "x",
                        1.5,
                        "x",
                        "x",
                        BigInteger.ONE,
                        BigInteger.ONE,
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
