package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"environment\":\"x\"" + "," + "\"metadataVersion\":1" + ","
            + "\"name\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"rotationInfo\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"status\":\"COMPLETED\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSecretSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.environment());
        values.add(selector.metadataVersion());
        values.add(selector.name());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.rotationInfo(GitLabSecretRotationInfoSelector::createdAt));
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecretSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabProjectSecretSelectorImpl::new, GitLabProjectSecretSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        1,
                        "x",
                        1.5,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabSecretStatus.COMPLETED);
    }
}
