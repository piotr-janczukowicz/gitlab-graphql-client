package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDevfileValidateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDevfileYamlIsNull() {
        final GitLabDevfileValidateInputBuilder builder = GitLabDevfileValidateInputBuilder.builder(
                        ModelCatalogFixtures.devfileValidateInput())
                .devfileYaml(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("devfileYaml");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDevfileValidateInput input =
                GitLabDevfileValidateInputBuilder.builder().devfileYaml("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("devfileYaml", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDevfileValidateInput input = GitLabDevfileValidateInputBuilder.builder()
                .clientMutationId("x")
                .devfileYaml("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("devfileYaml", "x"));
    }
}
