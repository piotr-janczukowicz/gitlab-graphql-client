package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerUpstreamTestInputTest {

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabContainerUpstreamTestInput value = GitLabContainerUpstreamTestInputBuilder.builder(
                        ModelCatalogFixtures.containerUpstreamTestInput())
                .password("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabContainerUpstreamTestInput input =
                GitLabContainerUpstreamTestInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabContainerUpstreamTestInput input = GitLabContainerUpstreamTestInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .url("x")
                .username("x")
                .password("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("url", "x"),
                        entry("username", "x"),
                        entry("password", "x"),
                        entry("id", "x"));
    }
}
