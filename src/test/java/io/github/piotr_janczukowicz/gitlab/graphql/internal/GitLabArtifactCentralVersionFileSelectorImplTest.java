package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenVersionFileSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralVersionFileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"__typename\":\"ArtifactCentralMavenVersionFile\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralVersionFileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabArtifactCentralMavenVersionFileSelector.class,
                GitLabArtifactCentralMavenVersionFileSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralVersionFileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralVersionFileSelectorImpl::new,
                GitLabArtifactCentralVersionFileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"));
    }
}
