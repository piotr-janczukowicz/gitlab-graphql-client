package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationFlowDefinitionCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenApplicationIdIsNull() {
        final GitLabCdApplicationFlowDefinitionCreateInputBuilder builder =
                GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder(
                                ModelCatalogFixtures.cdApplicationFlowDefinitionCreateInput())
                        .applicationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("applicationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenDefinitionIsNull() {
        final GitLabCdApplicationFlowDefinitionCreateInputBuilder builder =
                GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder(
                                ModelCatalogFixtures.cdApplicationFlowDefinitionCreateInput())
                        .definition(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("definition");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdApplicationFlowDefinitionCreateInput input =
                GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder()
                        .applicationId("x")
                        .definition("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("applicationId", "x"), entry("definition", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdApplicationFlowDefinitionCreateInput input =
                GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .applicationId("x")
                        .definition("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("applicationId", "x"), entry("definition", "x"));
    }
}
