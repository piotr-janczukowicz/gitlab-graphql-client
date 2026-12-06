package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnvironmentsCanaryIngressUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabEnvironmentsCanaryIngressUpdateInputBuilder builder =
                GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder(
                                ModelCatalogFixtures.environmentsCanaryIngressUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenWeightIsNull() {
        final GitLabEnvironmentsCanaryIngressUpdateInputBuilder builder =
                GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder(
                                ModelCatalogFixtures.environmentsCanaryIngressUpdateInput())
                        .weight(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("weight");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEnvironmentsCanaryIngressUpdateInput input =
                GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder()
                        .id("x")
                        .weight(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("weight", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEnvironmentsCanaryIngressUpdateInput input =
                GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .weight(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("weight", 1));
    }
}
