package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdArtifactSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdVersionSetEntrySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactSource\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"service\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"version\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"versionSet\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCdVersionSetEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactSource(GitLabCdArtifactSourceSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.service(GitLabCdServiceSelector::createdAt));
        values.add(selector.updatedAt());
        values.add(selector.version(GitLabCdVersionSelector::createdAt));
        values.add(selector.versionSet(GitLabCdVersionSetSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdVersionSetEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdVersionSetEntrySelectorImpl::new,
                GitLabCdVersionSetEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
