package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"appGroup\":\"x\"" + "," + "\"appName\":\"x\"" + ","
            + "\"appVersion\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"path\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.appGroup());
        values.add(selector.appName());
        values.add(selector.appVersion());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.path());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMavenMetadataSelectorImpl::new, GitLabMavenMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
