package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecurityExclusionUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabProjectSecurityExclusionUpdateInputBuilder builder =
                GitLabProjectSecurityExclusionUpdateInputBuilder.builder(
                                ModelCatalogFixtures.projectSecurityExclusionUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSecurityExclusionUpdateInput input =
                GitLabProjectSecurityExclusionUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecurityExclusionUpdateInput input =
                GitLabProjectSecurityExclusionUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .type(GitLabExclusionTypeEnum.PATH)
                        .scanner(GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION)
                        .value("x")
                        .active(true)
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("type", "PATH"),
                        entry("scanner", "SECRET_PUSH_PROTECTION"),
                        entry("value", "x"),
                        entry("active", true),
                        entry("description", "x"));
    }
}
