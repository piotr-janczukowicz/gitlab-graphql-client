package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"environment\":\"x\"" + "," + "\"group\":{\"achievementsPath\": \"x\"}"
            + "," + "\"metadataVersion\":1" + "," + "\"name\":\"x\"" + "," + "\"protected\":true" + ","
            + "\"rotationInfo\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"status\":\"COMPLETED\"" + "}";

    private static List<Object> readWithArguments(final GitLabGroupSecretSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.environment());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.metadataVersion());
        values.add(selector.name());
        values.add(selector.isProtected());
        values.add(selector.rotationInfo(GitLabSecretRotationInfoSelector::createdAt));
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSecretSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupSecretSelectorImpl::new, GitLabGroupSecretSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        1,
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabSecretStatus.COMPLETED);
    }
}
