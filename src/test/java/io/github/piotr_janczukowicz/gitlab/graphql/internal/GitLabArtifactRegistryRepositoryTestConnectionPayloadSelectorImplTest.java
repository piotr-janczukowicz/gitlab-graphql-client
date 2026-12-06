package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryHealthStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"httpStatus\":1" + "," + "\"lastHealthCheckedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"lastHealthStatus\":\"UNKNOWN\"" + "," + "\"passed\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.httpStatus());
        values.add(selector.lastHealthCheckedAt());
        values.add(selector.lastHealthStatus());
        values.add(selector.passed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImpl::new,
                GitLabArtifactRegistryRepositoryTestConnectionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabArtifactRegistryHealthStatus.UNKNOWN,
                        true);
    }
}
