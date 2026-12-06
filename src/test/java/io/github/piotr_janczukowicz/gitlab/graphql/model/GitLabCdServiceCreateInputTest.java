package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdServiceCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenApplicationIdIsNull() {
        final GitLabCdServiceCreateInputBuilder builder = GitLabCdServiceCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdServiceCreateInput())
                .applicationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("applicationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCdServiceCreateInputBuilder builder = GitLabCdServiceCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdServiceCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdServiceCreateInput input = GitLabCdServiceCreateInputBuilder.builder()
                .applicationId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("applicationId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdServiceCreateInput input = GitLabCdServiceCreateInputBuilder.builder()
                .clientMutationId("x")
                .applicationId("x")
                .name("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("applicationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"));
    }
}
